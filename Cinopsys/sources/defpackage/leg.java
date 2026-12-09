package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Trace;
import android.os.UserManager;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import com.cinopsys.movieshows.R;
import j$.time.DayOfWeek;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class leg implements jv3, h13 {
    public static final jy1 a;
    public static final jy1 b;
    public static final jy1 c;
    public static final jy1 d;
    public static final jy1 e;
    public static final qz4 f = new qz4(7);
    public static final e00 g = new e00(28);
    public static final c8h h = new c8h(0, new long[0], new Object[0]);

    static {
        byte b2 = 9;
        a = new jy1(b2);
        b = new jy1(b2);
        c = new jy1(b2);
        d = new jy1(b2);
        e = new jy1(b2);
    }

    public static final ArrayList A0(List list, et5 et5Var) {
        if (!((Boolean) et5Var.b()).booleanValue()) {
            return null;
        }
        okb okbVar = new okb((byte) 21);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sa9 sa9Var = (sa9) list.get(i);
            Object objO = sa9Var.O();
            objO.getClass();
            d85 d85VarC = ((i5h) objO).b().c(okbVar);
            arrayList.add(new k3b(sa9Var.I(ual.A(d85VarC.i(), d85VarC.i(), d85VarC.d(), d85VarC.d())), d85VarC.f()));
        }
        return arrayList;
    }

    public static final synchronized void B0(y9e y9eVar, LinkedHashMap linkedHashMap, SharedPreferences.Editor editor) {
        y9eVar.getClass();
        Map mapK = y9eVar.k();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapK);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Map map = (Map) entry.getValue();
            Map map2 = (Map) mapK.get(str);
            if (map2 == null) {
                map2 = np4.q;
            }
            linkedHashMap2.put(str, jk8.W(map, map2));
            editor.remove(y0(y9eVar, str));
        }
        editor.putString((String) ((cvg) y9eVar.u).getValue(), e9e.I(linkedHashMap2).toString());
    }

    public static final rr9 C0(pz3 pz3Var, int i) {
        rr9 rr9Var = ((rr9) pz3Var).q.x;
        if (rr9Var == null || (rr9Var.v & i) == 0) {
            return null;
        }
        while (rr9Var != null) {
            int i2 = rr9Var.u;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return rr9Var;
            }
            rr9Var = rr9Var.x;
        }
        return null;
    }

    public static h78 D0(h78 h78Var) {
        if (h78Var.isDone()) {
            return h78Var;
        }
        hu5 hu5Var = new hu5(h78Var);
        h78Var.a(hu5Var, x74.q);
        return hu5Var;
    }

    public static final sr9 E0(sr9 sr9Var, q1b q1bVar) {
        return sr9Var.K(new r1b(q1bVar));
    }

    public static final sr9 F0(sr9 sr9Var, float f2) {
        return sr9Var.K(new n1b(f2, f2, f2, f2));
    }

    public static c30 G(float f2, float f3, int i) {
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        return new c30(ick.i, Float.valueOf(f2), new f30(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final sr9 G0(sr9 sr9Var, float f2, float f3) {
        return sr9Var.K(new n1b(f2, f3, f2, f3));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0122  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0142  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x014d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0151  */
    /* JADX WARN: Code duplicated, block: B:120:0x0155  */
    /* JADX WARN: Code duplicated, block: B:121:0x0157  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:124:0x015c  */
    /* JADX WARN: Code duplicated, block: B:126:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0161  */
    /* JADX WARN: Code duplicated, block: B:129:0x0164  */
    /* JADX WARN: Code duplicated, block: B:130:0x0169  */
    /* JADX WARN: Code duplicated, block: B:132:0x016c  */
    /* JADX WARN: Code duplicated, block: B:133:0x016e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0172  */
    /* JADX WARN: Code duplicated, block: B:136:0x017a  */
    /* JADX WARN: Code duplicated, block: B:138:0x017f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0182  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x022f  */
    /* JADX WARN: Code duplicated, block: B:150:0x023e  */
    /* JADX WARN: Code duplicated, block: B:153:0x0247 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0249  */
    /* JADX WARN: Code duplicated, block: B:157:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0264  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:164:0x02df  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102 A[PHI: r21
      0x0102: PHI (r21v5 int) = (r21v4 int), (r21v26 int), (r21v27 int) binds: [B:82:0x00e6, B:91:0x0100, B:90:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    public static final void H(final b40 b40Var, sr9 sr9Var, final t5h t5hVar, gt5 gt5Var, int i, boolean z, int i2, int i3, Map map, io0 io0Var, uu5 uu5Var, final int i4, final int i5, final int i6) {
        int i7;
        sr9 sr9Var2;
        int i8;
        gt5 gt5Var2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean zI;
        int i25;
        boolean z3;
        final int i26;
        final io0 io0Var2;
        final int i27;
        final sr9 sr9Var3;
        final gt5 gt5Var3;
        final Map map2;
        final boolean z4;
        final int i28;
        f0d f0dVarW;
        sr9 sr9Var4;
        gt5 gt5Var4;
        int i29;
        boolean z5;
        int i30;
        int i31;
        int i32;
        Map map3;
        io0 io0Var3;
        boolean zB;
        fn5 fn5Var;
        pd8 pd8Var;
        int i33;
        int i34;
        boolean z6;
        Object objT;
        e4a e4aVar;
        boolean zG;
        Object objT2;
        boolean zI2;
        int i35;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1343466571);
        if ((i4 & 6) == 0) {
            i7 = (uu5Var2.g(b40Var) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i36 = i6 & 2;
        if (i36 == 0) {
            if ((i4 & 48) == 0) {
                sr9Var2 = sr9Var;
                i7 |= uu5Var2.g(sr9Var2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                if (uu5Var2.g(t5hVar)) {
                    i35 = 256;
                } else {
                    i35 = 128;
                }
                i7 |= i35;
            }
            i8 = i6 & 8;
            if (i8 != 0) {
                if ((i4 & 3072) == 0) {
                    gt5Var2 = gt5Var;
                    if (uu5Var2.i(gt5Var2)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i7 |= i9;
                }
                i10 = i6 & 16;
                if (i10 != 0) {
                    if ((i4 & 24576) == 0) {
                        i11 = i;
                        if (uu5Var2.e(i11)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i7 |= i12;
                    }
                    i13 = i6 & 32;
                    if (i13 != 0) {
                        i7 |= 196608;
                        z2 = z;
                    } else {
                        z2 = z;
                        if ((i4 & 196608) == 0) {
                            if (uu5Var2.h(z2)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i7 |= i14;
                        }
                    }
                    i15 = i6 & 64;
                    if (i15 != 0) {
                        i7 |= 1572864;
                        i16 = i2;
                    } else {
                        i16 = i2;
                        if ((i4 & 1572864) == 0) {
                            if (uu5Var2.e(i16)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i7 |= i17;
                        }
                    }
                    i18 = i6 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var2.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i7 |= i19;
                        }
                        i20 = i6 & 256;
                        i21 = 100663296;
                        if (i20 != 0) {
                            i7 |= i21;
                        } else if ((i4 & 100663296) == 0) {
                            if ((i4 & 134217728) == 0) {
                                zI2 = uu5Var2.g(map);
                            } else {
                                zI2 = uu5Var2.i(map);
                            }
                            if (zI2) {
                                i21 = 67108864;
                            } else {
                                i21 = 33554432;
                            }
                            i7 |= i21;
                        }
                        i22 = i7 | 805306368;
                        i23 = i6 & 1024;
                        if (i23 != 0) {
                            i24 = i5 | 6;
                        } else if ((i5 & 6) == 0) {
                            if ((i5 & 8) == 0) {
                                zI = uu5Var2.g(io0Var);
                            } else {
                                zI = uu5Var2.i(io0Var);
                            }
                            if (zI) {
                                i25 = 4;
                            } else {
                                i25 = 2;
                            }
                            i24 = i5 | i25;
                        } else {
                            i24 = i5;
                        }
                        if ((i22 & 306783379) == 306783378 || (i24 & 3) != 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var2.Y(i22 & 1, z3)) {
                            if (i36 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i8 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i10 != 0) {
                                i29 = 1;
                            } else {
                                i29 = i11;
                            }
                            if (i13 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i15 != 0) {
                                i30 = Integer.MAX_VALUE;
                            } else {
                                i30 = i16;
                            }
                            if (i18 != 0) {
                                i31 = 1;
                            } else {
                                i31 = i3;
                            }
                            if (i20 != 0) {
                                map3 = np4.q;
                                i32 = i22;
                            } else {
                                i32 = i22;
                                map3 = map;
                            }
                            if (i23 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i31, i30);
                            lra.z(uu5Var2.k(o7e.a));
                            uu5Var2.i0(1588900273);
                            uu5Var2.r(false);
                            zB = e40.b(b40Var);
                            boolean zF = bki.F(b40Var);
                            fn5Var = (fn5) uu5Var2.k(x13.g);
                            pd8Var = (pd8) uu5Var2.k(x13.k);
                            if (!zB || zF) {
                                i33 = i29;
                                i34 = i30;
                                uu5Var2.i0(1590336906);
                                z6 = (i32 & 14) == 4;
                                objT = uu5Var2.T();
                                jy1 jy1Var = a13.a;
                                if (z6 || objT == jy1Var) {
                                    objT = tl8.B(b40Var);
                                    uu5Var2.t0(objT);
                                }
                                e4aVar = (e4a) objT;
                                b40 b40Var2 = (b40) e4aVar.getValue();
                                zG = uu5Var2.g(e4aVar);
                                objT2 = uu5Var2.T();
                                if (zG || objT2 == jy1Var) {
                                    objT2 = new d6(e4aVar, (byte) 12);
                                    uu5Var2.t0(objT2);
                                }
                                int i37 = i32 << 6;
                                uu5Var2 = uu5Var2;
                                sr9 sr9Var5 = sr9Var4;
                                gt5 gt5Var5 = gt5Var4;
                                boolean z7 = z5;
                                K(sr9Var5, b40Var2, gt5Var5, zB, map3, t5hVar, i33, z7, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i37 & 3670016) | (i37 & 29360128) | (i37 & 234881024) | (i37 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                                gt5Var4 = gt5Var5;
                                z5 = z7;
                                sr9Var4 = sr9Var5;
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(1589195765);
                                of1.a(b40Var, t5hVar, fn5Var, pd8Var, null, z5, uu5Var2);
                                int i38 = i31;
                                sr9 sr9VarV0 = V0(sr9Var4, b40Var, t5hVar, gt5Var4, i29, z5, i30, i38, fn5Var, pd8Var, null, null, null, io0Var3);
                                i33 = i29;
                                i34 = i30;
                                i31 = i38;
                                sn1 sn1Var = sn1.c;
                                int iHashCode = Long.hashCode(uu5Var2.U);
                                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarV0);
                                scb scbVarM = uu5Var2.m();
                                u03.d.getClass();
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(ci7.l0);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(akd.y, uu5Var2, sn1Var);
                                tl8.P(akd.x, uu5Var2, scbVarM);
                                tl8.K(uu5Var2);
                                tl8.P(akd.w, uu5Var2, sr9VarF0);
                                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                                uu5Var2.r(true);
                                uu5Var2.r(false);
                                uu5Var2 = uu5Var2;
                            }
                            i28 = i33;
                            sr9Var3 = sr9Var4;
                            i27 = i34;
                            i26 = i31;
                            z4 = z5;
                            map2 = map3;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            uu5Var2.b0();
                            i26 = i3;
                            io0Var2 = io0Var;
                            i27 = i16;
                            sr9Var3 = sr9Var2;
                            gt5Var3 = gt5Var2;
                            map2 = map;
                            z4 = z2;
                            i28 = i11;
                        }
                        f0dVarW = uu5Var2.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: jf1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i4 | 1);
                                    int iK2 = nal.K(i5);
                                    b40 b40Var3 = b40Var;
                                    sr9 sr9Var6 = sr9Var3;
                                    t5h t5hVar2 = t5hVar;
                                    gt5 gt5Var6 = gt5Var3;
                                    byte b2 = i28;
                                    boolean z8 = z4;
                                    int i39 = i27;
                                    boolean z9 = i26;
                                    Map map4 = map2;
                                    io0 io0Var4 = io0Var2;
                                    short s = i6;
                                    leg.H(b40Var3, sr9Var6, t5hVar2, gt5Var6, b2, z8, i39, z9 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i7 |= 12582912;
                    i20 = i6 & 256;
                    i21 = 100663296;
                    if (i20 != 0) {
                        i7 |= i21;
                    } else if ((i4 & 100663296) == 0) {
                        if ((i4 & 134217728) == 0) {
                            zI2 = uu5Var2.g(map);
                        } else {
                            zI2 = uu5Var2.i(map);
                        }
                        if (zI2) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i7 | 805306368;
                    i23 = i6 & 1024;
                    if (i23 != 0) {
                        i24 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zI = uu5Var2.g(io0Var);
                        } else {
                            zI = uu5Var2.i(io0Var);
                        }
                        if (zI) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i5 | i25;
                    } else {
                        i24 = i5;
                    }
                    if ((i22 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (uu5Var2.Y(i22 & 1, z3)) {
                        if (i36 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i8 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i10 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i15 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i16;
                        }
                        if (i18 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i3;
                        }
                        if (i20 != 0) {
                            map3 = np4.q;
                            i32 = i22;
                        } else {
                            i32 = i22;
                            map3 = map;
                        }
                        if (i23 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i31, i30);
                        lra.z(uu5Var2.k(o7e.a));
                        uu5Var2.i0(1588900273);
                        uu5Var2.r(false);
                        zB = e40.b(b40Var);
                        boolean zF2 = bki.F(b40Var);
                        fn5Var = (fn5) uu5Var2.k(x13.g);
                        pd8Var = (pd8) uu5Var2.k(x13.k);
                        if (zB) {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var2 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var3 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i39 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var6 = sr9Var4;
                            gt5 gt5Var6 = gt5Var4;
                            boolean z8 = z5;
                            K(sr9Var6, b40Var3, gt5Var6, zB, map3, t5hVar, i33, z8, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i39 & 3670016) | (i39 & 29360128) | (i39 & 234881024) | (i39 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var6;
                            z5 = z8;
                            sr9Var4 = sr9Var6;
                            uu5Var2.r(false);
                        } else {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var3 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var4 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i310 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var7 = sr9Var4;
                            gt5 gt5Var7 = gt5Var4;
                            boolean z9 = z5;
                            K(sr9Var7, b40Var4, gt5Var7, zB, map3, t5hVar, i33, z9, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i310 & 3670016) | (i310 & 29360128) | (i310 & 234881024) | (i310 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var7;
                            z5 = z9;
                            sr9Var4 = sr9Var7;
                            uu5Var2.r(false);
                        }
                        i28 = i33;
                        sr9Var3 = sr9Var4;
                        i27 = i34;
                        i26 = i31;
                        z4 = z5;
                        map2 = map3;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        uu5Var2.b0();
                        i26 = i3;
                        io0Var2 = io0Var;
                        i27 = i16;
                        sr9Var3 = sr9Var2;
                        gt5Var3 = gt5Var2;
                        map2 = map;
                        z4 = z2;
                        i28 = i11;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: jf1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                int iK2 = nal.K(i5);
                                b40 b40Var5 = b40Var;
                                sr9 sr9Var8 = sr9Var3;
                                t5h t5hVar2 = t5hVar;
                                gt5 gt5Var8 = gt5Var3;
                                byte b2 = i28;
                                boolean z10 = z4;
                                int i311 = i27;
                                boolean z11 = i26;
                                Map map4 = map2;
                                io0 io0Var4 = io0Var2;
                                short s = i6;
                                leg.H(b40Var5, sr9Var8, t5hVar2, gt5Var8, b2, z10, i311, z11 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                                return woi.a;
                            }
                        };
                    }
                }
                i7 |= 24576;
                i11 = i;
                i13 = i6 & 32;
                if (i13 != 0) {
                    i7 |= 196608;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 196608) == 0) {
                        if (uu5Var2.h(z2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    i16 = i2;
                } else {
                    i16 = i2;
                    if ((i4 & 1572864) == 0) {
                        if (uu5Var2.e(i16)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var2.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    i21 = 100663296;
                    if (i20 != 0) {
                        i7 |= i21;
                    } else if ((i4 & 100663296) == 0) {
                        if ((i4 & 134217728) == 0) {
                            zI2 = uu5Var2.g(map);
                        } else {
                            zI2 = uu5Var2.i(map);
                        }
                        if (zI2) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i7 | 805306368;
                    i23 = i6 & 1024;
                    if (i23 != 0) {
                        i24 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zI = uu5Var2.g(io0Var);
                        } else {
                            zI = uu5Var2.i(io0Var);
                        }
                        if (zI) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i5 | i25;
                    } else {
                        i24 = i5;
                    }
                    if ((i22 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (uu5Var2.Y(i22 & 1, z3)) {
                        if (i36 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i8 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i10 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i15 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i16;
                        }
                        if (i18 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i3;
                        }
                        if (i20 != 0) {
                            map3 = np4.q;
                            i32 = i22;
                        } else {
                            i32 = i22;
                            map3 = map;
                        }
                        if (i23 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i31, i30);
                        lra.z(uu5Var2.k(o7e.a));
                        uu5Var2.i0(1588900273);
                        uu5Var2.r(false);
                        zB = e40.b(b40Var);
                        boolean zF3 = bki.F(b40Var);
                        fn5Var = (fn5) uu5Var2.k(x13.g);
                        pd8Var = (pd8) uu5Var2.k(x13.k);
                        if (zB) {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var4 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var5 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i311 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var8 = sr9Var4;
                            gt5 gt5Var8 = gt5Var4;
                            boolean z10 = z5;
                            K(sr9Var8, b40Var5, gt5Var8, zB, map3, t5hVar, i33, z10, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i311 & 3670016) | (i311 & 29360128) | (i311 & 234881024) | (i311 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var8;
                            z5 = z10;
                            sr9Var4 = sr9Var8;
                            uu5Var2.r(false);
                        } else {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var5 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var6 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i312 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var9 = sr9Var4;
                            gt5 gt5Var9 = gt5Var4;
                            boolean z11 = z5;
                            K(sr9Var9, b40Var6, gt5Var9, zB, map3, t5hVar, i33, z11, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i312 & 3670016) | (i312 & 29360128) | (i312 & 234881024) | (i312 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var9;
                            z5 = z11;
                            sr9Var4 = sr9Var9;
                            uu5Var2.r(false);
                        }
                        i28 = i33;
                        sr9Var3 = sr9Var4;
                        i27 = i34;
                        i26 = i31;
                        z4 = z5;
                        map2 = map3;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        uu5Var2.b0();
                        i26 = i3;
                        io0Var2 = io0Var;
                        i27 = i16;
                        sr9Var3 = sr9Var2;
                        gt5Var3 = gt5Var2;
                        map2 = map;
                        z4 = z2;
                        i28 = i11;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: jf1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                int iK2 = nal.K(i5);
                                b40 b40Var7 = b40Var;
                                sr9 sr9Var10 = sr9Var3;
                                t5h t5hVar2 = t5hVar;
                                gt5 gt5Var10 = gt5Var3;
                                byte b2 = i28;
                                boolean z12 = z4;
                                int i313 = i27;
                                boolean z13 = i26;
                                Map map4 = map2;
                                io0 io0Var4 = io0Var2;
                                short s = i6;
                                leg.H(b40Var7, sr9Var10, t5hVar2, gt5Var10, b2, z12, i313, z13 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                                return woi.a;
                            }
                        };
                    }
                }
                i7 |= 12582912;
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF4 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var6 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var7 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i313 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var10 = sr9Var4;
                        gt5 gt5Var10 = gt5Var4;
                        boolean z12 = z5;
                        K(sr9Var10, b40Var7, gt5Var10, zB, map3, t5hVar, i33, z12, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i313 & 3670016) | (i313 & 29360128) | (i313 & 234881024) | (i313 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var10;
                        z5 = z12;
                        sr9Var4 = sr9Var10;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var7 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var8 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i314 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var11 = sr9Var4;
                        gt5 gt5Var11 = gt5Var4;
                        boolean z13 = z5;
                        K(sr9Var11, b40Var8, gt5Var11, zB, map3, t5hVar, i33, z13, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i314 & 3670016) | (i314 & 29360128) | (i314 & 234881024) | (i314 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var11;
                        z5 = z13;
                        sr9Var4 = sr9Var11;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var9 = b40Var;
                            sr9 sr9Var12 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var12 = gt5Var3;
                            byte b2 = i28;
                            boolean z14 = z4;
                            int i315 = i27;
                            boolean z15 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var9, sr9Var12, t5hVar2, gt5Var12, b2, z14, i315, z15 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 3072;
            gt5Var2 = gt5Var;
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i4 & 24576) == 0) {
                    i11 = i;
                    if (uu5Var2.e(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 32;
                if (i13 != 0) {
                    i7 |= 196608;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 196608) == 0) {
                        if (uu5Var2.h(z2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    i16 = i2;
                } else {
                    i16 = i2;
                    if ((i4 & 1572864) == 0) {
                        if (uu5Var2.e(i16)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var2.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    i21 = 100663296;
                    if (i20 != 0) {
                        i7 |= i21;
                    } else if ((i4 & 100663296) == 0) {
                        if ((i4 & 134217728) == 0) {
                            zI2 = uu5Var2.g(map);
                        } else {
                            zI2 = uu5Var2.i(map);
                        }
                        if (zI2) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i7 | 805306368;
                    i23 = i6 & 1024;
                    if (i23 != 0) {
                        i24 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zI = uu5Var2.g(io0Var);
                        } else {
                            zI = uu5Var2.i(io0Var);
                        }
                        if (zI) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i5 | i25;
                    } else {
                        i24 = i5;
                    }
                    if ((i22 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (uu5Var2.Y(i22 & 1, z3)) {
                        if (i36 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i8 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i10 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i15 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i16;
                        }
                        if (i18 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i3;
                        }
                        if (i20 != 0) {
                            map3 = np4.q;
                            i32 = i22;
                        } else {
                            i32 = i22;
                            map3 = map;
                        }
                        if (i23 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i31, i30);
                        lra.z(uu5Var2.k(o7e.a));
                        uu5Var2.i0(1588900273);
                        uu5Var2.r(false);
                        zB = e40.b(b40Var);
                        boolean zF5 = bki.F(b40Var);
                        fn5Var = (fn5) uu5Var2.k(x13.g);
                        pd8Var = (pd8) uu5Var2.k(x13.k);
                        if (zB) {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var8 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var9 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i315 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var12 = sr9Var4;
                            gt5 gt5Var12 = gt5Var4;
                            boolean z14 = z5;
                            K(sr9Var12, b40Var9, gt5Var12, zB, map3, t5hVar, i33, z14, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i315 & 3670016) | (i315 & 29360128) | (i315 & 234881024) | (i315 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var12;
                            z5 = z14;
                            sr9Var4 = sr9Var12;
                            uu5Var2.r(false);
                        } else {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var9 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var10 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i316 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var13 = sr9Var4;
                            gt5 gt5Var13 = gt5Var4;
                            boolean z15 = z5;
                            K(sr9Var13, b40Var10, gt5Var13, zB, map3, t5hVar, i33, z15, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i316 & 3670016) | (i316 & 29360128) | (i316 & 234881024) | (i316 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var13;
                            z5 = z15;
                            sr9Var4 = sr9Var13;
                            uu5Var2.r(false);
                        }
                        i28 = i33;
                        sr9Var3 = sr9Var4;
                        i27 = i34;
                        i26 = i31;
                        z4 = z5;
                        map2 = map3;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        uu5Var2.b0();
                        i26 = i3;
                        io0Var2 = io0Var;
                        i27 = i16;
                        sr9Var3 = sr9Var2;
                        gt5Var3 = gt5Var2;
                        map2 = map;
                        z4 = z2;
                        i28 = i11;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: jf1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                int iK2 = nal.K(i5);
                                b40 b40Var11 = b40Var;
                                sr9 sr9Var14 = sr9Var3;
                                t5h t5hVar2 = t5hVar;
                                gt5 gt5Var14 = gt5Var3;
                                byte b2 = i28;
                                boolean z16 = z4;
                                int i317 = i27;
                                boolean z17 = i26;
                                Map map4 = map2;
                                io0 io0Var4 = io0Var2;
                                short s = i6;
                                leg.H(b40Var11, sr9Var14, t5hVar2, gt5Var14, b2, z16, i317, z17 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                                return woi.a;
                            }
                        };
                    }
                }
                i7 |= 12582912;
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF6 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var10 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var11 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i317 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var14 = sr9Var4;
                        gt5 gt5Var14 = gt5Var4;
                        boolean z16 = z5;
                        K(sr9Var14, b40Var11, gt5Var14, zB, map3, t5hVar, i33, z16, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i317 & 3670016) | (i317 & 29360128) | (i317 & 234881024) | (i317 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var14;
                        z5 = z16;
                        sr9Var4 = sr9Var14;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var11 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var12 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i318 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var15 = sr9Var4;
                        gt5 gt5Var15 = gt5Var4;
                        boolean z17 = z5;
                        K(sr9Var15, b40Var12, gt5Var15, zB, map3, t5hVar, i33, z17, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i318 & 3670016) | (i318 & 29360128) | (i318 & 234881024) | (i318 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var15;
                        z5 = z17;
                        sr9Var4 = sr9Var15;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var13 = b40Var;
                            sr9 sr9Var16 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var16 = gt5Var3;
                            byte b2 = i28;
                            boolean z18 = z4;
                            int i319 = i27;
                            boolean z19 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var13, sr9Var16, t5hVar2, gt5Var16, b2, z18, i319, z19 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 24576;
            i11 = i;
            i13 = i6 & 32;
            if (i13 != 0) {
                i7 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i4 & 196608) == 0) {
                    if (uu5Var2.h(z2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                i16 = i2;
            } else {
                i16 = i2;
                if ((i4 & 1572864) == 0) {
                    if (uu5Var2.e(i16)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var2.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF7 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var12 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var13 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i319 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var16 = sr9Var4;
                        gt5 gt5Var16 = gt5Var4;
                        boolean z18 = z5;
                        K(sr9Var16, b40Var13, gt5Var16, zB, map3, t5hVar, i33, z18, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i319 & 3670016) | (i319 & 29360128) | (i319 & 234881024) | (i319 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var16;
                        z5 = z18;
                        sr9Var4 = sr9Var16;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var13 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var14 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i3110 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var17 = sr9Var4;
                        gt5 gt5Var17 = gt5Var4;
                        boolean z19 = z5;
                        K(sr9Var17, b40Var14, gt5Var17, zB, map3, t5hVar, i33, z19, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3110 & 3670016) | (i3110 & 29360128) | (i3110 & 234881024) | (i3110 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var17;
                        z5 = z19;
                        sr9Var4 = sr9Var17;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var15 = b40Var;
                            sr9 sr9Var18 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var18 = gt5Var3;
                            byte b2 = i28;
                            boolean z110 = z4;
                            int i3111 = i27;
                            boolean z111 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var15, sr9Var18, t5hVar2, gt5Var18, b2, z110, i3111, z111 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 12582912;
            i20 = i6 & 256;
            i21 = 100663296;
            if (i20 != 0) {
                i7 |= i21;
            } else if ((i4 & 100663296) == 0) {
                if ((i4 & 134217728) == 0) {
                    zI2 = uu5Var2.g(map);
                } else {
                    zI2 = uu5Var2.i(map);
                }
                if (zI2) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i7 | 805306368;
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zI = uu5Var2.g(io0Var);
                } else {
                    zI = uu5Var2.i(io0Var);
                }
                if (zI) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            if ((i22 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var2.Y(i22 & 1, z3)) {
                if (i36 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i8 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i10 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i15 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i16;
                }
                if (i18 != 0) {
                    i31 = 1;
                } else {
                    i31 = i3;
                }
                if (i20 != 0) {
                    map3 = np4.q;
                    i32 = i22;
                } else {
                    i32 = i22;
                    map3 = map;
                }
                if (i23 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i31, i30);
                lra.z(uu5Var2.k(o7e.a));
                uu5Var2.i0(1588900273);
                uu5Var2.r(false);
                zB = e40.b(b40Var);
                boolean zF8 = bki.F(b40Var);
                fn5Var = (fn5) uu5Var2.k(x13.g);
                pd8Var = (pd8) uu5Var2.k(x13.k);
                if (zB) {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var14 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var15 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i3111 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var18 = sr9Var4;
                    gt5 gt5Var18 = gt5Var4;
                    boolean z110 = z5;
                    K(sr9Var18, b40Var15, gt5Var18, zB, map3, t5hVar, i33, z110, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3111 & 3670016) | (i3111 & 29360128) | (i3111 & 234881024) | (i3111 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var18;
                    z5 = z110;
                    sr9Var4 = sr9Var18;
                    uu5Var2.r(false);
                } else {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var15 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var16 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i3112 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var19 = sr9Var4;
                    gt5 gt5Var19 = gt5Var4;
                    boolean z111 = z5;
                    K(sr9Var19, b40Var16, gt5Var19, zB, map3, t5hVar, i33, z111, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3112 & 3670016) | (i3112 & 29360128) | (i3112 & 234881024) | (i3112 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var19;
                    z5 = z111;
                    sr9Var4 = sr9Var19;
                    uu5Var2.r(false);
                }
                i28 = i33;
                sr9Var3 = sr9Var4;
                i27 = i34;
                i26 = i31;
                z4 = z5;
                map2 = map3;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                uu5Var2.b0();
                i26 = i3;
                io0Var2 = io0Var;
                i27 = i16;
                sr9Var3 = sr9Var2;
                gt5Var3 = gt5Var2;
                map2 = map;
                z4 = z2;
                i28 = i11;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jf1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var17 = b40Var;
                        sr9 sr9Var110 = sr9Var3;
                        t5h t5hVar2 = t5hVar;
                        gt5 gt5Var110 = gt5Var3;
                        byte b2 = i28;
                        boolean z112 = z4;
                        int i3113 = i27;
                        boolean z113 = i26;
                        Map map4 = map2;
                        io0 io0Var4 = io0Var2;
                        short s = i6;
                        leg.H(b40Var17, sr9Var110, t5hVar2, gt5Var110, b2, z112, i3113, z113 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 48;
        sr9Var2 = sr9Var;
        if ((i4 & 384) == 0) {
            if (uu5Var2.g(t5hVar)) {
                i35 = 256;
            } else {
                i35 = 128;
            }
            i7 |= i35;
        }
        i8 = i6 & 8;
        if (i8 != 0) {
            if ((i4 & 3072) == 0) {
                gt5Var2 = gt5Var;
                if (uu5Var2.i(gt5Var2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i7 |= i9;
            }
            i10 = i6 & 16;
            if (i10 != 0) {
                if ((i4 & 24576) == 0) {
                    i11 = i;
                    if (uu5Var2.e(i11)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i7 |= i12;
                }
                i13 = i6 & 32;
                if (i13 != 0) {
                    i7 |= 196608;
                    z2 = z;
                } else {
                    z2 = z;
                    if ((i4 & 196608) == 0) {
                        if (uu5Var2.h(z2)) {
                            i14 = 131072;
                        } else {
                            i14 = 65536;
                        }
                        i7 |= i14;
                    }
                }
                i15 = i6 & 64;
                if (i15 != 0) {
                    i7 |= 1572864;
                    i16 = i2;
                } else {
                    i16 = i2;
                    if ((i4 & 1572864) == 0) {
                        if (uu5Var2.e(i16)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i7 |= i17;
                    }
                }
                i18 = i6 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var2.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i7 |= i19;
                    }
                    i20 = i6 & 256;
                    i21 = 100663296;
                    if (i20 != 0) {
                        i7 |= i21;
                    } else if ((i4 & 100663296) == 0) {
                        if ((i4 & 134217728) == 0) {
                            zI2 = uu5Var2.g(map);
                        } else {
                            zI2 = uu5Var2.i(map);
                        }
                        if (zI2) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i7 |= i21;
                    }
                    i22 = i7 | 805306368;
                    i23 = i6 & 1024;
                    if (i23 != 0) {
                        i24 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        if ((i5 & 8) == 0) {
                            zI = uu5Var2.g(io0Var);
                        } else {
                            zI = uu5Var2.i(io0Var);
                        }
                        if (zI) {
                            i25 = 4;
                        } else {
                            i25 = 2;
                        }
                        i24 = i5 | i25;
                    } else {
                        i24 = i5;
                    }
                    if ((i22 & 306783379) == 306783378) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    if (uu5Var2.Y(i22 & 1, z3)) {
                        if (i36 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i8 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i10 != 0) {
                            i29 = 1;
                        } else {
                            i29 = i11;
                        }
                        if (i13 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i15 != 0) {
                            i30 = Integer.MAX_VALUE;
                        } else {
                            i30 = i16;
                        }
                        if (i18 != 0) {
                            i31 = 1;
                        } else {
                            i31 = i3;
                        }
                        if (i20 != 0) {
                            map3 = np4.q;
                            i32 = i22;
                        } else {
                            i32 = i22;
                            map3 = map;
                        }
                        if (i23 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i31, i30);
                        lra.z(uu5Var2.k(o7e.a));
                        uu5Var2.i0(1588900273);
                        uu5Var2.r(false);
                        zB = e40.b(b40Var);
                        boolean zF9 = bki.F(b40Var);
                        fn5Var = (fn5) uu5Var2.k(x13.g);
                        pd8Var = (pd8) uu5Var2.k(x13.k);
                        if (zB) {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var16 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var17 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i3113 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var110 = sr9Var4;
                            gt5 gt5Var110 = gt5Var4;
                            boolean z112 = z5;
                            K(sr9Var110, b40Var17, gt5Var110, zB, map3, t5hVar, i33, z112, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3113 & 3670016) | (i3113 & 29360128) | (i3113 & 234881024) | (i3113 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var110;
                            z5 = z112;
                            sr9Var4 = sr9Var110;
                            uu5Var2.r(false);
                        } else {
                            i33 = i29;
                            i34 = i30;
                            uu5Var2.i0(1590336906);
                            if ((i32 & 14) == 4) {
                            }
                            objT = uu5Var2.T();
                            jy1 jy1Var17 = a13.a;
                            if (z6) {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            } else {
                                objT = tl8.B(b40Var);
                                uu5Var2.t0(objT);
                            }
                            e4aVar = (e4a) objT;
                            b40 b40Var18 = (b40) e4aVar.getValue();
                            zG = uu5Var2.g(e4aVar);
                            objT2 = uu5Var2.T();
                            if (zG) {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            } else {
                                objT2 = new d6(e4aVar, (byte) 12);
                                uu5Var2.t0(objT2);
                            }
                            int i3114 = i32 << 6;
                            uu5Var2 = uu5Var2;
                            sr9 sr9Var111 = sr9Var4;
                            gt5 gt5Var111 = gt5Var4;
                            boolean z113 = z5;
                            K(sr9Var111, b40Var18, gt5Var111, zB, map3, t5hVar, i33, z113, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3114 & 3670016) | (i3114 & 29360128) | (i3114 & 234881024) | (i3114 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                            gt5Var4 = gt5Var111;
                            z5 = z113;
                            sr9Var4 = sr9Var111;
                            uu5Var2.r(false);
                        }
                        i28 = i33;
                        sr9Var3 = sr9Var4;
                        i27 = i34;
                        i26 = i31;
                        z4 = z5;
                        map2 = map3;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        uu5Var2.b0();
                        i26 = i3;
                        io0Var2 = io0Var;
                        i27 = i16;
                        sr9Var3 = sr9Var2;
                        gt5Var3 = gt5Var2;
                        map2 = map;
                        z4 = z2;
                        i28 = i11;
                    }
                    f0dVarW = uu5Var2.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: jf1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                int iK2 = nal.K(i5);
                                b40 b40Var19 = b40Var;
                                sr9 sr9Var112 = sr9Var3;
                                t5h t5hVar2 = t5hVar;
                                gt5 gt5Var112 = gt5Var3;
                                byte b2 = i28;
                                boolean z114 = z4;
                                int i3115 = i27;
                                boolean z115 = i26;
                                Map map4 = map2;
                                io0 io0Var4 = io0Var2;
                                short s = i6;
                                leg.H(b40Var19, sr9Var112, t5hVar2, gt5Var112, b2, z114, i3115, z115 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                                return woi.a;
                            }
                        };
                    }
                }
                i7 |= 12582912;
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF10 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var18 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var19 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i3115 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var112 = sr9Var4;
                        gt5 gt5Var112 = gt5Var4;
                        boolean z114 = z5;
                        K(sr9Var112, b40Var19, gt5Var112, zB, map3, t5hVar, i33, z114, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3115 & 3670016) | (i3115 & 29360128) | (i3115 & 234881024) | (i3115 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var112;
                        z5 = z114;
                        sr9Var4 = sr9Var112;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var19 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var110 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i3116 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var113 = sr9Var4;
                        gt5 gt5Var113 = gt5Var4;
                        boolean z115 = z5;
                        K(sr9Var113, b40Var110, gt5Var113, zB, map3, t5hVar, i33, z115, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3116 & 3670016) | (i3116 & 29360128) | (i3116 & 234881024) | (i3116 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var113;
                        z5 = z115;
                        sr9Var4 = sr9Var113;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var111 = b40Var;
                            sr9 sr9Var114 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var114 = gt5Var3;
                            byte b2 = i28;
                            boolean z116 = z4;
                            int i3117 = i27;
                            boolean z117 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var111, sr9Var114, t5hVar2, gt5Var114, b2, z116, i3117, z117 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 24576;
            i11 = i;
            i13 = i6 & 32;
            if (i13 != 0) {
                i7 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i4 & 196608) == 0) {
                    if (uu5Var2.h(z2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                i16 = i2;
            } else {
                i16 = i2;
                if ((i4 & 1572864) == 0) {
                    if (uu5Var2.e(i16)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var2.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF11 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var110 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var111 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i3117 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var114 = sr9Var4;
                        gt5 gt5Var114 = gt5Var4;
                        boolean z116 = z5;
                        K(sr9Var114, b40Var111, gt5Var114, zB, map3, t5hVar, i33, z116, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3117 & 3670016) | (i3117 & 29360128) | (i3117 & 234881024) | (i3117 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var114;
                        z5 = z116;
                        sr9Var4 = sr9Var114;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var111 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var112 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i3118 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var115 = sr9Var4;
                        gt5 gt5Var115 = gt5Var4;
                        boolean z117 = z5;
                        K(sr9Var115, b40Var112, gt5Var115, zB, map3, t5hVar, i33, z117, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3118 & 3670016) | (i3118 & 29360128) | (i3118 & 234881024) | (i3118 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var115;
                        z5 = z117;
                        sr9Var4 = sr9Var115;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var113 = b40Var;
                            sr9 sr9Var116 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var116 = gt5Var3;
                            byte b2 = i28;
                            boolean z118 = z4;
                            int i3119 = i27;
                            boolean z119 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var113, sr9Var116, t5hVar2, gt5Var116, b2, z118, i3119, z119 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 12582912;
            i20 = i6 & 256;
            i21 = 100663296;
            if (i20 != 0) {
                i7 |= i21;
            } else if ((i4 & 100663296) == 0) {
                if ((i4 & 134217728) == 0) {
                    zI2 = uu5Var2.g(map);
                } else {
                    zI2 = uu5Var2.i(map);
                }
                if (zI2) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i7 | 805306368;
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zI = uu5Var2.g(io0Var);
                } else {
                    zI = uu5Var2.i(io0Var);
                }
                if (zI) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            if ((i22 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var2.Y(i22 & 1, z3)) {
                if (i36 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i8 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i10 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i15 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i16;
                }
                if (i18 != 0) {
                    i31 = 1;
                } else {
                    i31 = i3;
                }
                if (i20 != 0) {
                    map3 = np4.q;
                    i32 = i22;
                } else {
                    i32 = i22;
                    map3 = map;
                }
                if (i23 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i31, i30);
                lra.z(uu5Var2.k(o7e.a));
                uu5Var2.i0(1588900273);
                uu5Var2.r(false);
                zB = e40.b(b40Var);
                boolean zF12 = bki.F(b40Var);
                fn5Var = (fn5) uu5Var2.k(x13.g);
                pd8Var = (pd8) uu5Var2.k(x13.k);
                if (zB) {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var112 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var113 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i3119 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var116 = sr9Var4;
                    gt5 gt5Var116 = gt5Var4;
                    boolean z118 = z5;
                    K(sr9Var116, b40Var113, gt5Var116, zB, map3, t5hVar, i33, z118, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i3119 & 3670016) | (i3119 & 29360128) | (i3119 & 234881024) | (i3119 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var116;
                    z5 = z118;
                    sr9Var4 = sr9Var116;
                    uu5Var2.r(false);
                } else {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var113 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var114 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i31110 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var117 = sr9Var4;
                    gt5 gt5Var117 = gt5Var4;
                    boolean z119 = z5;
                    K(sr9Var117, b40Var114, gt5Var117, zB, map3, t5hVar, i33, z119, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31110 & 3670016) | (i31110 & 29360128) | (i31110 & 234881024) | (i31110 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var117;
                    z5 = z119;
                    sr9Var4 = sr9Var117;
                    uu5Var2.r(false);
                }
                i28 = i33;
                sr9Var3 = sr9Var4;
                i27 = i34;
                i26 = i31;
                z4 = z5;
                map2 = map3;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                uu5Var2.b0();
                i26 = i3;
                io0Var2 = io0Var;
                i27 = i16;
                sr9Var3 = sr9Var2;
                gt5Var3 = gt5Var2;
                map2 = map;
                z4 = z2;
                i28 = i11;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jf1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var115 = b40Var;
                        sr9 sr9Var118 = sr9Var3;
                        t5h t5hVar2 = t5hVar;
                        gt5 gt5Var118 = gt5Var3;
                        byte b2 = i28;
                        boolean z1110 = z4;
                        int i31111 = i27;
                        boolean z1111 = i26;
                        Map map4 = map2;
                        io0 io0Var4 = io0Var2;
                        short s = i6;
                        leg.H(b40Var115, sr9Var118, t5hVar2, gt5Var118, b2, z1110, i31111, z1111 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 3072;
        gt5Var2 = gt5Var;
        i10 = i6 & 16;
        if (i10 != 0) {
            if ((i4 & 24576) == 0) {
                i11 = i;
                if (uu5Var2.e(i11)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i7 |= i12;
            }
            i13 = i6 & 32;
            if (i13 != 0) {
                i7 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i4 & 196608) == 0) {
                    if (uu5Var2.h(z2)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i7 |= i14;
                }
            }
            i15 = i6 & 64;
            if (i15 != 0) {
                i7 |= 1572864;
                i16 = i2;
            } else {
                i16 = i2;
                if ((i4 & 1572864) == 0) {
                    if (uu5Var2.e(i16)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i7 |= i17;
                }
            }
            i18 = i6 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var2.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i7 |= i19;
                }
                i20 = i6 & 256;
                i21 = 100663296;
                if (i20 != 0) {
                    i7 |= i21;
                } else if ((i4 & 100663296) == 0) {
                    if ((i4 & 134217728) == 0) {
                        zI2 = uu5Var2.g(map);
                    } else {
                        zI2 = uu5Var2.i(map);
                    }
                    if (zI2) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i7 |= i21;
                }
                i22 = i7 | 805306368;
                i23 = i6 & 1024;
                if (i23 != 0) {
                    i24 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if ((i5 & 8) == 0) {
                        zI = uu5Var2.g(io0Var);
                    } else {
                        zI = uu5Var2.i(io0Var);
                    }
                    if (zI) {
                        i25 = 4;
                    } else {
                        i25 = 2;
                    }
                    i24 = i5 | i25;
                } else {
                    i24 = i5;
                }
                if ((i22 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (uu5Var2.Y(i22 & 1, z3)) {
                    if (i36 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i8 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i10 != 0) {
                        i29 = 1;
                    } else {
                        i29 = i11;
                    }
                    if (i13 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i15 != 0) {
                        i30 = Integer.MAX_VALUE;
                    } else {
                        i30 = i16;
                    }
                    if (i18 != 0) {
                        i31 = 1;
                    } else {
                        i31 = i3;
                    }
                    if (i20 != 0) {
                        map3 = np4.q;
                        i32 = i22;
                    } else {
                        i32 = i22;
                        map3 = map;
                    }
                    if (i23 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i31, i30);
                    lra.z(uu5Var2.k(o7e.a));
                    uu5Var2.i0(1588900273);
                    uu5Var2.r(false);
                    zB = e40.b(b40Var);
                    boolean zF13 = bki.F(b40Var);
                    fn5Var = (fn5) uu5Var2.k(x13.g);
                    pd8Var = (pd8) uu5Var2.k(x13.k);
                    if (zB) {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var114 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var115 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i31111 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var118 = sr9Var4;
                        gt5 gt5Var118 = gt5Var4;
                        boolean z1110 = z5;
                        K(sr9Var118, b40Var115, gt5Var118, zB, map3, t5hVar, i33, z1110, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31111 & 3670016) | (i31111 & 29360128) | (i31111 & 234881024) | (i31111 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var118;
                        z5 = z1110;
                        sr9Var4 = sr9Var118;
                        uu5Var2.r(false);
                    } else {
                        i33 = i29;
                        i34 = i30;
                        uu5Var2.i0(1590336906);
                        if ((i32 & 14) == 4) {
                        }
                        objT = uu5Var2.T();
                        jy1 jy1Var115 = a13.a;
                        if (z6) {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        } else {
                            objT = tl8.B(b40Var);
                            uu5Var2.t0(objT);
                        }
                        e4aVar = (e4a) objT;
                        b40 b40Var116 = (b40) e4aVar.getValue();
                        zG = uu5Var2.g(e4aVar);
                        objT2 = uu5Var2.T();
                        if (zG) {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d6(e4aVar, (byte) 12);
                            uu5Var2.t0(objT2);
                        }
                        int i31112 = i32 << 6;
                        uu5Var2 = uu5Var2;
                        sr9 sr9Var119 = sr9Var4;
                        gt5 gt5Var119 = gt5Var4;
                        boolean z1111 = z5;
                        K(sr9Var119, b40Var116, gt5Var119, zB, map3, t5hVar, i33, z1111, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31112 & 3670016) | (i31112 & 29360128) | (i31112 & 234881024) | (i31112 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                        gt5Var4 = gt5Var119;
                        z5 = z1111;
                        sr9Var4 = sr9Var119;
                        uu5Var2.r(false);
                    }
                    i28 = i33;
                    sr9Var3 = sr9Var4;
                    i27 = i34;
                    i26 = i31;
                    z4 = z5;
                    map2 = map3;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    uu5Var2.b0();
                    i26 = i3;
                    io0Var2 = io0Var;
                    i27 = i16;
                    sr9Var3 = sr9Var2;
                    gt5Var3 = gt5Var2;
                    map2 = map;
                    z4 = z2;
                    i28 = i11;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: jf1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var117 = b40Var;
                            sr9 sr9Var1110 = sr9Var3;
                            t5h t5hVar2 = t5hVar;
                            gt5 gt5Var1110 = gt5Var3;
                            byte b2 = i28;
                            boolean z1112 = z4;
                            int i31113 = i27;
                            boolean z1113 = i26;
                            Map map4 = map2;
                            io0 io0Var4 = io0Var2;
                            short s = i6;
                            leg.H(b40Var117, sr9Var1110, t5hVar2, gt5Var1110, b2, z1112, i31113, z1113 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                            return woi.a;
                        }
                    };
                }
            }
            i7 |= 12582912;
            i20 = i6 & 256;
            i21 = 100663296;
            if (i20 != 0) {
                i7 |= i21;
            } else if ((i4 & 100663296) == 0) {
                if ((i4 & 134217728) == 0) {
                    zI2 = uu5Var2.g(map);
                } else {
                    zI2 = uu5Var2.i(map);
                }
                if (zI2) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i7 | 805306368;
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zI = uu5Var2.g(io0Var);
                } else {
                    zI = uu5Var2.i(io0Var);
                }
                if (zI) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            if ((i22 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var2.Y(i22 & 1, z3)) {
                if (i36 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i8 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i10 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i15 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i16;
                }
                if (i18 != 0) {
                    i31 = 1;
                } else {
                    i31 = i3;
                }
                if (i20 != 0) {
                    map3 = np4.q;
                    i32 = i22;
                } else {
                    i32 = i22;
                    map3 = map;
                }
                if (i23 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i31, i30);
                lra.z(uu5Var2.k(o7e.a));
                uu5Var2.i0(1588900273);
                uu5Var2.r(false);
                zB = e40.b(b40Var);
                boolean zF14 = bki.F(b40Var);
                fn5Var = (fn5) uu5Var2.k(x13.g);
                pd8Var = (pd8) uu5Var2.k(x13.k);
                if (zB) {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var116 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var117 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i31113 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var1110 = sr9Var4;
                    gt5 gt5Var1110 = gt5Var4;
                    boolean z1112 = z5;
                    K(sr9Var1110, b40Var117, gt5Var1110, zB, map3, t5hVar, i33, z1112, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31113 & 3670016) | (i31113 & 29360128) | (i31113 & 234881024) | (i31113 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var1110;
                    z5 = z1112;
                    sr9Var4 = sr9Var1110;
                    uu5Var2.r(false);
                } else {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var117 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var118 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i31114 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var1111 = sr9Var4;
                    gt5 gt5Var1111 = gt5Var4;
                    boolean z1113 = z5;
                    K(sr9Var1111, b40Var118, gt5Var1111, zB, map3, t5hVar, i33, z1113, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31114 & 3670016) | (i31114 & 29360128) | (i31114 & 234881024) | (i31114 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var1111;
                    z5 = z1113;
                    sr9Var4 = sr9Var1111;
                    uu5Var2.r(false);
                }
                i28 = i33;
                sr9Var3 = sr9Var4;
                i27 = i34;
                i26 = i31;
                z4 = z5;
                map2 = map3;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                uu5Var2.b0();
                i26 = i3;
                io0Var2 = io0Var;
                i27 = i16;
                sr9Var3 = sr9Var2;
                gt5Var3 = gt5Var2;
                map2 = map;
                z4 = z2;
                i28 = i11;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jf1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var119 = b40Var;
                        sr9 sr9Var1112 = sr9Var3;
                        t5h t5hVar2 = t5hVar;
                        gt5 gt5Var1112 = gt5Var3;
                        byte b2 = i28;
                        boolean z1114 = z4;
                        int i31115 = i27;
                        boolean z1115 = i26;
                        Map map4 = map2;
                        io0 io0Var4 = io0Var2;
                        short s = i6;
                        leg.H(b40Var119, sr9Var1112, t5hVar2, gt5Var1112, b2, z1114, i31115, z1115 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 24576;
        i11 = i;
        i13 = i6 & 32;
        if (i13 != 0) {
            i7 |= 196608;
            z2 = z;
        } else {
            z2 = z;
            if ((i4 & 196608) == 0) {
                if (uu5Var2.h(z2)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i7 |= i14;
            }
        }
        i15 = i6 & 64;
        if (i15 != 0) {
            i7 |= 1572864;
            i16 = i2;
        } else {
            i16 = i2;
            if ((i4 & 1572864) == 0) {
                if (uu5Var2.e(i16)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i7 |= i17;
            }
        }
        i18 = i6 & 128;
        if (i18 != 0) {
            if ((i4 & 12582912) == 0) {
                if (uu5Var2.e(i3)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i7 |= i19;
            }
            i20 = i6 & 256;
            i21 = 100663296;
            if (i20 != 0) {
                i7 |= i21;
            } else if ((i4 & 100663296) == 0) {
                if ((i4 & 134217728) == 0) {
                    zI2 = uu5Var2.g(map);
                } else {
                    zI2 = uu5Var2.i(map);
                }
                if (zI2) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i7 |= i21;
            }
            i22 = i7 | 805306368;
            i23 = i6 & 1024;
            if (i23 != 0) {
                i24 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if ((i5 & 8) == 0) {
                    zI = uu5Var2.g(io0Var);
                } else {
                    zI = uu5Var2.i(io0Var);
                }
                if (zI) {
                    i25 = 4;
                } else {
                    i25 = 2;
                }
                i24 = i5 | i25;
            } else {
                i24 = i5;
            }
            if ((i22 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var2.Y(i22 & 1, z3)) {
                if (i36 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i8 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i10 != 0) {
                    i29 = 1;
                } else {
                    i29 = i11;
                }
                if (i13 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i15 != 0) {
                    i30 = Integer.MAX_VALUE;
                } else {
                    i30 = i16;
                }
                if (i18 != 0) {
                    i31 = 1;
                } else {
                    i31 = i3;
                }
                if (i20 != 0) {
                    map3 = np4.q;
                    i32 = i22;
                } else {
                    i32 = i22;
                    map3 = map;
                }
                if (i23 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i31, i30);
                lra.z(uu5Var2.k(o7e.a));
                uu5Var2.i0(1588900273);
                uu5Var2.r(false);
                zB = e40.b(b40Var);
                boolean zF15 = bki.F(b40Var);
                fn5Var = (fn5) uu5Var2.k(x13.g);
                pd8Var = (pd8) uu5Var2.k(x13.k);
                if (zB) {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var118 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var119 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i31115 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var1112 = sr9Var4;
                    gt5 gt5Var1112 = gt5Var4;
                    boolean z1114 = z5;
                    K(sr9Var1112, b40Var119, gt5Var1112, zB, map3, t5hVar, i33, z1114, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31115 & 3670016) | (i31115 & 29360128) | (i31115 & 234881024) | (i31115 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var1112;
                    z5 = z1114;
                    sr9Var4 = sr9Var1112;
                    uu5Var2.r(false);
                } else {
                    i33 = i29;
                    i34 = i30;
                    uu5Var2.i0(1590336906);
                    if ((i32 & 14) == 4) {
                    }
                    objT = uu5Var2.T();
                    jy1 jy1Var119 = a13.a;
                    if (z6) {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    } else {
                        objT = tl8.B(b40Var);
                        uu5Var2.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    b40 b40Var1110 = (b40) e4aVar.getValue();
                    zG = uu5Var2.g(e4aVar);
                    objT2 = uu5Var2.T();
                    if (zG) {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    } else {
                        objT2 = new d6(e4aVar, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    int i31116 = i32 << 6;
                    uu5Var2 = uu5Var2;
                    sr9 sr9Var1113 = sr9Var4;
                    gt5 gt5Var1113 = gt5Var4;
                    boolean z1115 = z5;
                    K(sr9Var1113, b40Var1110, gt5Var1113, zB, map3, t5hVar, i33, z1115, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31116 & 3670016) | (i31116 & 29360128) | (i31116 & 234881024) | (i31116 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                    gt5Var4 = gt5Var1113;
                    z5 = z1115;
                    sr9Var4 = sr9Var1113;
                    uu5Var2.r(false);
                }
                i28 = i33;
                sr9Var3 = sr9Var4;
                i27 = i34;
                i26 = i31;
                z4 = z5;
                map2 = map3;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                uu5Var2.b0();
                i26 = i3;
                io0Var2 = io0Var;
                i27 = i16;
                sr9Var3 = sr9Var2;
                gt5Var3 = gt5Var2;
                map2 = map;
                z4 = z2;
                i28 = i11;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: jf1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var1111 = b40Var;
                        sr9 sr9Var1114 = sr9Var3;
                        t5h t5hVar2 = t5hVar;
                        gt5 gt5Var1114 = gt5Var3;
                        byte b2 = i28;
                        boolean z1116 = z4;
                        int i31117 = i27;
                        boolean z1117 = i26;
                        Map map4 = map2;
                        io0 io0Var4 = io0Var2;
                        short s = i6;
                        leg.H(b40Var1111, sr9Var1114, t5hVar2, gt5Var1114, b2, z1116, i31117, z1117 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 12582912;
        i20 = i6 & 256;
        i21 = 100663296;
        if (i20 != 0) {
            i7 |= i21;
        } else if ((i4 & 100663296) == 0) {
            if ((i4 & 134217728) == 0) {
                zI2 = uu5Var2.g(map);
            } else {
                zI2 = uu5Var2.i(map);
            }
            if (zI2) {
                i21 = 67108864;
            } else {
                i21 = 33554432;
            }
            i7 |= i21;
        }
        i22 = i7 | 805306368;
        i23 = i6 & 1024;
        if (i23 != 0) {
            i24 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if ((i5 & 8) == 0) {
                zI = uu5Var2.g(io0Var);
            } else {
                zI = uu5Var2.i(io0Var);
            }
            if (zI) {
                i25 = 4;
            } else {
                i25 = 2;
            }
            i24 = i5 | i25;
        } else {
            i24 = i5;
        }
        if ((i22 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (uu5Var2.Y(i22 & 1, z3)) {
            if (i36 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i8 != 0) {
                gt5Var4 = null;
            } else {
                gt5Var4 = gt5Var2;
            }
            if (i10 != 0) {
                i29 = 1;
            } else {
                i29 = i11;
            }
            if (i13 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i15 != 0) {
                i30 = Integer.MAX_VALUE;
            } else {
                i30 = i16;
            }
            if (i18 != 0) {
                i31 = 1;
            } else {
                i31 = i3;
            }
            if (i20 != 0) {
                map3 = np4.q;
                i32 = i22;
            } else {
                i32 = i22;
                map3 = map;
            }
            if (i23 != 0) {
                io0Var3 = null;
            } else {
                io0Var3 = io0Var;
            }
            v76.j0(i31, i30);
            lra.z(uu5Var2.k(o7e.a));
            uu5Var2.i0(1588900273);
            uu5Var2.r(false);
            zB = e40.b(b40Var);
            boolean zF16 = bki.F(b40Var);
            fn5Var = (fn5) uu5Var2.k(x13.g);
            pd8Var = (pd8) uu5Var2.k(x13.k);
            if (zB) {
                i33 = i29;
                i34 = i30;
                uu5Var2.i0(1590336906);
                if ((i32 & 14) == 4) {
                }
                objT = uu5Var2.T();
                jy1 jy1Var1110 = a13.a;
                if (z6) {
                    objT = tl8.B(b40Var);
                    uu5Var2.t0(objT);
                } else {
                    objT = tl8.B(b40Var);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                b40 b40Var1111 = (b40) e4aVar.getValue();
                zG = uu5Var2.g(e4aVar);
                objT2 = uu5Var2.T();
                if (zG) {
                    objT2 = new d6(e4aVar, (byte) 12);
                    uu5Var2.t0(objT2);
                } else {
                    objT2 = new d6(e4aVar, (byte) 12);
                    uu5Var2.t0(objT2);
                }
                int i31117 = i32 << 6;
                uu5Var2 = uu5Var2;
                sr9 sr9Var1114 = sr9Var4;
                gt5 gt5Var1114 = gt5Var4;
                boolean z1116 = z5;
                K(sr9Var1114, b40Var1111, gt5Var1114, zB, map3, t5hVar, i33, z1116, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31117 & 3670016) | (i31117 & 29360128) | (i31117 & 234881024) | (i31117 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                gt5Var4 = gt5Var1114;
                z5 = z1116;
                sr9Var4 = sr9Var1114;
                uu5Var2.r(false);
            } else {
                i33 = i29;
                i34 = i30;
                uu5Var2.i0(1590336906);
                if ((i32 & 14) == 4) {
                }
                objT = uu5Var2.T();
                jy1 jy1Var1111 = a13.a;
                if (z6) {
                    objT = tl8.B(b40Var);
                    uu5Var2.t0(objT);
                } else {
                    objT = tl8.B(b40Var);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                b40 b40Var1112 = (b40) e4aVar.getValue();
                zG = uu5Var2.g(e4aVar);
                objT2 = uu5Var2.T();
                if (zG) {
                    objT2 = new d6(e4aVar, (byte) 12);
                    uu5Var2.t0(objT2);
                } else {
                    objT2 = new d6(e4aVar, (byte) 12);
                    uu5Var2.t0(objT2);
                }
                int i31118 = i32 << 6;
                uu5Var2 = uu5Var2;
                sr9 sr9Var1115 = sr9Var4;
                gt5 gt5Var1115 = gt5Var4;
                boolean z1117 = z5;
                K(sr9Var1115, b40Var1112, gt5Var1115, zB, map3, t5hVar, i33, z1117, i34, i31, fn5Var, pd8Var, (gt5) objT2, io0Var3, uu5Var2, ((i32 >> 3) & 910) | ((i32 >> 12) & 57344) | ((i32 << 9) & 458752) | (i31118 & 3670016) | (i31118 & 29360128) | (i31118 & 234881024) | (i31118 & 1879048192), 512 | ((i32 >> 18) & 7168) | ((i24 << 15) & 458752));
                gt5Var4 = gt5Var1115;
                z5 = z1117;
                sr9Var4 = sr9Var1115;
                uu5Var2.r(false);
            }
            i28 = i33;
            sr9Var3 = sr9Var4;
            i27 = i34;
            i26 = i31;
            z4 = z5;
            map2 = map3;
            gt5Var3 = gt5Var4;
            io0Var2 = io0Var3;
        } else {
            uu5Var2.b0();
            i26 = i3;
            io0Var2 = io0Var;
            i27 = i16;
            sr9Var3 = sr9Var2;
            gt5Var3 = gt5Var2;
            map2 = map;
            z4 = z2;
            i28 = i11;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jf1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i4 | 1);
                    int iK2 = nal.K(i5);
                    b40 b40Var1113 = b40Var;
                    sr9 sr9Var1116 = sr9Var3;
                    t5h t5hVar2 = t5hVar;
                    gt5 gt5Var1116 = gt5Var3;
                    byte b2 = i28;
                    boolean z1118 = z4;
                    int i31119 = i27;
                    boolean z1119 = i26;
                    Map map4 = map2;
                    io0 io0Var4 = io0Var2;
                    short s = i6;
                    leg.H(b40Var1113, sr9Var1116, t5hVar2, gt5Var1116, b2, z1118, i31119, z1119 ? 1 : 0, map4, io0Var4, (uu5) obj, iK, iK2, s);
                    return woi.a;
                }
            };
        }
    }

    public static sr9 H0(sr9 sr9Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        return G0(sr9Var, f2, f3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0129  */
    /* JADX WARN: Code duplicated, block: B:108:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0132  */
    /* JADX WARN: Code duplicated, block: B:112:0x0137  */
    /* JADX WARN: Code duplicated, block: B:113:0x013a  */
    /* JADX WARN: Code duplicated, block: B:115:0x013e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x0143  */
    /* JADX WARN: Code duplicated, block: B:119:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x0148  */
    /* JADX WARN: Code duplicated, block: B:122:0x014d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0151  */
    /* JADX WARN: Code duplicated, block: B:125:0x0153  */
    /* JADX WARN: Code duplicated, block: B:127:0x0157  */
    /* JADX WARN: Code duplicated, block: B:128:0x015a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0167  */
    /* JADX WARN: Code duplicated, block: B:133:0x018e  */
    /* JADX WARN: Code duplicated, block: B:144:0x01de  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:151:0x023d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0243  */
    /* JADX WARN: Code duplicated, block: B:154:0x026d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0271  */
    /* JADX WARN: Code duplicated, block: B:159:0x0287  */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bf A[PHI: r17
      0x00bf: PHI (r17v1 int) = (r17v0 int), (r17v9 int), (r17v10 int) binds: [B:66:0x00ac, B:72:0x00bd, B:71:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0103  */
    /* JADX WARN: Code duplicated, block: B:96:0x0106  */
    public static final void I(final String str, sr9 sr9Var, t5h t5hVar, gt5 gt5Var, int i, boolean z, int i2, int i3, io0 io0Var, uu5 uu5Var, final int i4, final int i5) {
        int i6;
        sr9 sr9Var2;
        int i7;
        t5h t5hVar2;
        int i8;
        int i9;
        gt5 gt5Var2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zI;
        int i22;
        boolean z3;
        final String str2;
        final int i23;
        final io0 io0Var2;
        final sr9 sr9Var3;
        final t5h t5hVar3;
        final gt5 gt5Var3;
        final int i24;
        final boolean z4;
        final int i25;
        f0d f0dVarW;
        sr9 sr9Var4;
        t5h t5hVar4;
        gt5 gt5Var4;
        io0 io0Var3;
        final fn5 fn5Var;
        final pd8 pd8Var;
        Executor executor;
        sr9 sr9VarV0;
        uu5Var.k0(-1040751001);
        if ((i4 & 6) == 0) {
            i6 = (uu5Var.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i26 = i5 & 2;
        if (i26 == 0) {
            if ((i4 & 48) == 0) {
                sr9Var2 = sr9Var;
                i6 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    t5hVar2 = t5hVar;
                    if (uu5Var.g(t5hVar2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & 3072) == 0) {
                        gt5Var2 = gt5Var;
                        if (uu5Var.i(gt5Var2)) {
                            i10 = 2048;
                        } else {
                            i10 = 1024;
                        }
                        i6 |= i10;
                    }
                    i11 = i5 & 16;
                    if (i11 != 0) {
                        if ((i4 & 24576) == 0) {
                            i12 = i;
                            if (uu5Var.e(i12)) {
                                i13 = 16384;
                            } else {
                                i13 = 8192;
                            }
                            i6 |= i13;
                        }
                        i14 = i5 & 32;
                        if (i14 != 0) {
                            if ((196608 & i4) == 0) {
                                z2 = z;
                                if (uu5Var.h(z2)) {
                                    i15 = 131072;
                                } else {
                                    i15 = 65536;
                                }
                                i6 |= i15;
                            }
                            i16 = i5 & 64;
                            i17 = 1572864;
                            if (i16 != 0) {
                                i6 |= i17;
                            } else if ((i4 & 1572864) == 0) {
                                if (uu5Var.e(i2)) {
                                    i17 = 1048576;
                                } else {
                                    i17 = 524288;
                                }
                                i6 |= i17;
                            }
                            i18 = i5 & 128;
                            if (i18 != 0) {
                                if ((i4 & 12582912) == 0) {
                                    if (uu5Var.e(i3)) {
                                        i19 = 8388608;
                                    } else {
                                        i19 = 4194304;
                                    }
                                    i6 |= i19;
                                }
                                i20 = i6 | 100663296;
                                i21 = i5 & 512;
                                if (i21 != 0) {
                                    i20 = i6 | 905969664;
                                } else if ((805306368 & i4) == 0) {
                                    if ((1073741824 & i4) == 0) {
                                        zI = uu5Var.g(io0Var);
                                    } else {
                                        zI = uu5Var.i(io0Var);
                                    }
                                    if (zI) {
                                        i22 = 536870912;
                                    } else {
                                        i22 = 268435456;
                                    }
                                    i20 |= i22;
                                }
                                if ((i20 & 306783379) != 306783378) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (uu5Var.Y(i20 & 1, z3)) {
                                    if (i26 != 0) {
                                        sr9Var4 = pr9.q;
                                    } else {
                                        sr9Var4 = sr9Var2;
                                    }
                                    if (i7 != 0) {
                                        t5hVar4 = t5h.d;
                                    } else {
                                        t5hVar4 = t5hVar2;
                                    }
                                    if (i9 != 0) {
                                        gt5Var4 = null;
                                    } else {
                                        gt5Var4 = gt5Var2;
                                    }
                                    if (i11 != 0) {
                                        i24 = 1;
                                    } else {
                                        i24 = i12;
                                    }
                                    if (i14 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = z2;
                                    }
                                    if (i16 != 0) {
                                        i23 = Integer.MAX_VALUE;
                                    } else {
                                        i23 = i2;
                                    }
                                    if (i18 != 0) {
                                        i25 = 1;
                                    } else {
                                        i25 = i3;
                                    }
                                    if (i21 != 0) {
                                        io0Var3 = null;
                                    } else {
                                        io0Var3 = io0Var;
                                    }
                                    v76.j0(i25, i23);
                                    if (uu5Var.k(o7e.a) == null) {
                                        w46.o();
                                        return;
                                    }
                                    uu5Var.i0(357055103);
                                    uu5Var.r(false);
                                    fn5Var = (fn5) uu5Var.k(x13.g);
                                    pd8Var = (pd8) uu5Var.k(x13.k);
                                    executor = (Executor) uu5Var.k(of1.a);
                                    if (executor == null && of1.b(str.length())) {
                                        uu5Var.i0(-2126998198);
                                        final eh7 eh7Var = (eh7) uu5Var.k(x13.j);
                                        final w04 w04Var = (w04) uu5Var.k(x13.e);
                                        try {
                                            final boolean z5 = z4;
                                            final t5h t5hVar5 = t5hVar4;
                                            try {
                                                Runnable runnable = new Runnable() { // from class: mf1
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        d4a d4aVarC;
                                                        t5h t5hVar6 = t5hVar5;
                                                        eh7 eh7Var2 = eh7Var;
                                                        String str3 = str;
                                                        w04 w04Var2 = w04Var;
                                                        fn5 fn5Var2 = fn5Var;
                                                        boolean z6 = z5;
                                                        pd8 pd8Var2 = pd8Var;
                                                        Trace.beginSection("BackgroundTextMeasurement");
                                                        try {
                                                            syf syfVarH = xyf.h();
                                                            d4a d4aVar = syfVarH instanceof d4a ? (d4a) syfVarH : null;
                                                            if (d4aVar == null || (d4aVarC = d4aVar.C(null, null)) == null) {
                                                                throw new IllegalStateException("Cannot create a mutable snapshot of a read-only snapshot");
                                                            }
                                                            try {
                                                                syf syfVarJ = d4aVarC.j();
                                                                try {
                                                                    t5h t5hVarH0 = qgl.h0(t5hVar6, eh7Var2);
                                                                    mp4 mp4Var = mp4.q;
                                                                    new dw(str3, t5hVarH0, mp4Var, mp4Var, fn5Var2, pd8Var2, w04Var2, z6).C.c();
                                                                    AtomicBoolean atomicBoolean = of1.b;
                                                                    if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
                                                                        BreakIterator.getLineInstance();
                                                                    }
                                                                    syf.q(syfVarJ);
                                                                    d4aVarC.w().x();
                                                                    d4aVarC.c();
                                                                    Trace.endSection();
                                                                } catch (Throwable th) {
                                                                    syf.q(syfVarJ);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                try {
                                                                    throw th2;
                                                                } catch (Throwable th3) {
                                                                    d4aVarC.c();
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            Trace.endSection();
                                                            throw th4;
                                                        }
                                                    }
                                                };
                                                t5hVar4 = t5hVar5;
                                                fn5Var = fn5Var;
                                                z4 = z5;
                                                pd8Var = pd8Var;
                                                executor.execute(runnable);
                                            } catch (RejectedExecutionException unused) {
                                                t5hVar4 = t5hVar5;
                                                fn5Var = fn5Var;
                                                z4 = z5;
                                                pd8Var = pd8Var;
                                            }
                                        } catch (RejectedExecutionException unused2) {
                                        }
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-2125363537);
                                        uu5Var.r(false);
                                    }
                                    if (gt5Var4 == null || io0Var3 != null) {
                                        str2 = str;
                                        sr9Var4 = sr9Var4;
                                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                    } else {
                                        str2 = str;
                                        sr9VarV0 = sr9Var4.K(new n5h(str2, t5hVar4, fn5Var, pd8Var, i24, z4, i23, i25));
                                    }
                                    sn1 sn1Var = sn1.c;
                                    int iHashCode = Long.hashCode(uu5Var.U);
                                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarV0);
                                    scb scbVarM = uu5Var.m();
                                    u03.d.getClass();
                                    uu5Var.m0();
                                    if (uu5Var.T) {
                                        uu5Var.l(ci7.l0);
                                    } else {
                                        uu5Var.w0();
                                    }
                                    tl8.P(akd.y, uu5Var, sn1Var);
                                    tl8.P(akd.x, uu5Var, scbVarM);
                                    tl8.K(uu5Var);
                                    tl8.P(akd.w, uu5Var, sr9VarF0);
                                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                                    uu5Var.r(true);
                                    sr9Var3 = sr9Var4;
                                    t5hVar3 = t5hVar4;
                                    gt5Var3 = gt5Var4;
                                    io0Var2 = io0Var3;
                                } else {
                                    str2 = str;
                                    uu5Var.b0();
                                    i23 = i2;
                                    io0Var2 = io0Var;
                                    sr9Var3 = sr9Var2;
                                    t5hVar3 = t5hVar2;
                                    gt5Var3 = gt5Var2;
                                    i24 = i12;
                                    z4 = z2;
                                    i25 = i3;
                                }
                                f0dVarW = uu5Var.w();
                                if (f0dVarW != null) {
                                    f0dVarW.d = new ut5() { // from class: if1
                                        @Override // defpackage.ut5
                                        public final Object p(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                            return woi.a;
                                        }
                                    };
                                }
                            }
                            i6 |= 12582912;
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var2 = sn1.c;
                                int iHashCode2 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM2 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var2);
                                tl8.P(akd.x, uu5Var, scbVarM2);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF1);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 196608;
                        z2 = z;
                        i16 = i5 & 64;
                        i17 = 1572864;
                        if (i16 != 0) {
                            i6 |= i17;
                        } else if ((i4 & 1572864) == 0) {
                            if (uu5Var.e(i2)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 128;
                        if (i18 != 0) {
                            if ((i4 & 12582912) == 0) {
                                if (uu5Var.e(i3)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var3 = sn1.c;
                                int iHashCode3 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM3 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var3);
                                tl8.P(akd.x, uu5Var, scbVarM3);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF2);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 12582912;
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var4 = sn1.c;
                            int iHashCode4 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM4 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var4);
                            tl8.P(akd.x, uu5Var, scbVarM4);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF3);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 24576;
                    i12 = i;
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        if ((196608 & i4) == 0) {
                            z2 = z;
                            if (uu5Var.h(z2)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        i17 = 1572864;
                        if (i16 != 0) {
                            i6 |= i17;
                        } else if ((i4 & 1572864) == 0) {
                            if (uu5Var.e(i2)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 128;
                        if (i18 != 0) {
                            if ((i4 & 12582912) == 0) {
                                if (uu5Var.e(i3)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var5 = sn1.c;
                                int iHashCode5 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM5 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var5);
                                tl8.P(akd.x, uu5Var, scbVarM5);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF4);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode5));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 12582912;
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var6 = sn1.c;
                            int iHashCode6 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM6 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var6);
                            tl8.P(akd.x, uu5Var, scbVarM6);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF5);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode6));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    z2 = z;
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var7 = sn1.c;
                            int iHashCode7 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM7 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var7);
                            tl8.P(akd.x, uu5Var, scbVarM7);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF6);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode7));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var8 = sn1.c;
                        int iHashCode8 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM8 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var8);
                        tl8.P(akd.x, uu5Var, scbVarM8);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF7);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode8));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 3072;
                gt5Var2 = gt5Var;
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        i12 = i;
                        if (uu5Var.e(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        if ((196608 & i4) == 0) {
                            z2 = z;
                            if (uu5Var.h(z2)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        i17 = 1572864;
                        if (i16 != 0) {
                            i6 |= i17;
                        } else if ((i4 & 1572864) == 0) {
                            if (uu5Var.e(i2)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 128;
                        if (i18 != 0) {
                            if ((i4 & 12582912) == 0) {
                                if (uu5Var.e(i3)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var9 = sn1.c;
                                int iHashCode9 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM9 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var9);
                                tl8.P(akd.x, uu5Var, scbVarM9);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF8);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode9));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 12582912;
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var10 = sn1.c;
                            int iHashCode10 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM10 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var10);
                            tl8.P(akd.x, uu5Var, scbVarM10);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF9);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode10));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    z2 = z;
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var11 = sn1.c;
                            int iHashCode11 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF10 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM11 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var11);
                            tl8.P(akd.x, uu5Var, scbVarM11);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF10);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var12 = sn1.c;
                        int iHashCode12 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF11 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM12 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var12);
                        tl8.P(akd.x, uu5Var, scbVarM12);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode12));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i;
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var13 = sn1.c;
                            int iHashCode13 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM13 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var13);
                            tl8.P(akd.x, uu5Var, scbVarM13);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF12);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode13));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var14 = sn1.c;
                        int iHashCode14 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF13 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM14 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var14);
                        tl8.P(akd.x, uu5Var, scbVarM14);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF13);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode14));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var15 = sn1.c;
                        int iHashCode15 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF14 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM15 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var15);
                        tl8.P(akd.x, uu5Var, scbVarM15);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF14);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode15));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var16 = sn1.c;
                    int iHashCode16 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM16 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var16);
                    tl8.P(akd.x, uu5Var, scbVarM16);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF15);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode16));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 384;
            t5hVar2 = t5hVar;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    gt5Var2 = gt5Var;
                    if (uu5Var.i(gt5Var2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        i12 = i;
                        if (uu5Var.e(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        if ((196608 & i4) == 0) {
                            z2 = z;
                            if (uu5Var.h(z2)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        i17 = 1572864;
                        if (i16 != 0) {
                            i6 |= i17;
                        } else if ((i4 & 1572864) == 0) {
                            if (uu5Var.e(i2)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 128;
                        if (i18 != 0) {
                            if ((i4 & 12582912) == 0) {
                                if (uu5Var.e(i3)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var17 = sn1.c;
                                int iHashCode17 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF16 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM17 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var17);
                                tl8.P(akd.x, uu5Var, scbVarM17);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF16);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode17));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 12582912;
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var18 = sn1.c;
                            int iHashCode18 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF17 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM18 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var18);
                            tl8.P(akd.x, uu5Var, scbVarM18);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF17);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode18));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    z2 = z;
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var19 = sn1.c;
                            int iHashCode19 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF18 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM19 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var19);
                            tl8.P(akd.x, uu5Var, scbVarM19);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF18);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode19));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var110 = sn1.c;
                        int iHashCode110 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF19 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM110 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var110);
                        tl8.P(akd.x, uu5Var, scbVarM110);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF19);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode110));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i;
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var111 = sn1.c;
                            int iHashCode111 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF110 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM111 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var111);
                            tl8.P(akd.x, uu5Var, scbVarM111);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF110);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var112 = sn1.c;
                        int iHashCode112 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF111 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM112 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var112);
                        tl8.P(akd.x, uu5Var, scbVarM112);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode112));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var113 = sn1.c;
                        int iHashCode113 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF112 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM113 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var113);
                        tl8.P(akd.x, uu5Var, scbVarM113);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF112);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode113));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var114 = sn1.c;
                    int iHashCode114 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF113 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM114 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var114);
                    tl8.P(akd.x, uu5Var, scbVarM114);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF113);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode114));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            gt5Var2 = gt5Var;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    i12 = i;
                    if (uu5Var.e(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var115 = sn1.c;
                            int iHashCode115 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF114 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM115 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var115);
                            tl8.P(akd.x, uu5Var, scbVarM115);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF114);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode115));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var116 = sn1.c;
                        int iHashCode116 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF115 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM116 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var116);
                        tl8.P(akd.x, uu5Var, scbVarM116);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF115);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode116));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var117 = sn1.c;
                        int iHashCode117 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF116 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM117 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var117);
                        tl8.P(akd.x, uu5Var, scbVarM117);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF116);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode117));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var118 = sn1.c;
                    int iHashCode118 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF117 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM118 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var118);
                    tl8.P(akd.x, uu5Var, scbVarM118);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF117);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode118));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i;
            i14 = i5 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var119 = sn1.c;
                        int iHashCode119 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF118 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM119 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var119);
                        tl8.P(akd.x, uu5Var, scbVarM119);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF118);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode119));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var1110 = sn1.c;
                    int iHashCode1110 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF119 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM1110 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var1110);
                    tl8.P(akd.x, uu5Var, scbVarM1110);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF119);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1110));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            i16 = i5 & 64;
            i17 = 1572864;
            if (i16 != 0) {
                i6 |= i17;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.e(i2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            i18 = i5 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var1111 = sn1.c;
                    int iHashCode1111 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF1110 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM1111 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var1111);
                    tl8.P(akd.x, uu5Var, scbVarM1111);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1110);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var1112 = sn1.c;
                int iHashCode1112 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF1111 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM1112 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var1112);
                tl8.P(akd.x, uu5Var, scbVarM1112);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1112));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 48;
        sr9Var2 = sr9Var;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                t5hVar2 = t5hVar;
                if (uu5Var.g(t5hVar2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & 3072) == 0) {
                    gt5Var2 = gt5Var;
                    if (uu5Var.i(gt5Var2)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 16;
                if (i11 != 0) {
                    if ((i4 & 24576) == 0) {
                        i12 = i;
                        if (uu5Var.e(i12)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i6 |= i13;
                    }
                    i14 = i5 & 32;
                    if (i14 != 0) {
                        if ((196608 & i4) == 0) {
                            z2 = z;
                            if (uu5Var.h(z2)) {
                                i15 = 131072;
                            } else {
                                i15 = 65536;
                            }
                            i6 |= i15;
                        }
                        i16 = i5 & 64;
                        i17 = 1572864;
                        if (i16 != 0) {
                            i6 |= i17;
                        } else if ((i4 & 1572864) == 0) {
                            if (uu5Var.e(i2)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        i18 = i5 & 128;
                        if (i18 != 0) {
                            if ((i4 & 12582912) == 0) {
                                if (uu5Var.e(i3)) {
                                    i19 = 8388608;
                                } else {
                                    i19 = 4194304;
                                }
                                i6 |= i19;
                            }
                            i20 = i6 | 100663296;
                            i21 = i5 & 512;
                            if (i21 != 0) {
                                i20 = i6 | 905969664;
                            } else if ((805306368 & i4) == 0) {
                                if ((1073741824 & i4) == 0) {
                                    zI = uu5Var.g(io0Var);
                                } else {
                                    zI = uu5Var.i(io0Var);
                                }
                                if (zI) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i20 |= i22;
                            }
                            if ((i20 & 306783379) != 306783378) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (uu5Var.Y(i20 & 1, z3)) {
                                if (i26 != 0) {
                                    sr9Var4 = pr9.q;
                                } else {
                                    sr9Var4 = sr9Var2;
                                }
                                if (i7 != 0) {
                                    t5hVar4 = t5h.d;
                                } else {
                                    t5hVar4 = t5hVar2;
                                }
                                if (i9 != 0) {
                                    gt5Var4 = null;
                                } else {
                                    gt5Var4 = gt5Var2;
                                }
                                if (i11 != 0) {
                                    i24 = 1;
                                } else {
                                    i24 = i12;
                                }
                                if (i14 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                if (i16 != 0) {
                                    i23 = Integer.MAX_VALUE;
                                } else {
                                    i23 = i2;
                                }
                                if (i18 != 0) {
                                    i25 = 1;
                                } else {
                                    i25 = i3;
                                }
                                if (i21 != 0) {
                                    io0Var3 = null;
                                } else {
                                    io0Var3 = io0Var;
                                }
                                v76.j0(i25, i23);
                                if (uu5Var.k(o7e.a) == null) {
                                    w46.o();
                                    return;
                                }
                                uu5Var.i0(357055103);
                                uu5Var.r(false);
                                fn5Var = (fn5) uu5Var.k(x13.g);
                                pd8Var = (pd8) uu5Var.k(x13.k);
                                executor = (Executor) uu5Var.k(of1.a);
                                if (executor == null) {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-2125363537);
                                    uu5Var.r(false);
                                }
                                if (gt5Var4 == null) {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                } else {
                                    str2 = str;
                                    sr9Var4 = sr9Var4;
                                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                                }
                                sn1 sn1Var1113 = sn1.c;
                                int iHashCode1113 = Long.hashCode(uu5Var.U);
                                sr9 sr9VarF1112 = v7h.f0(uu5Var, sr9VarV0);
                                scb scbVarM1113 = uu5Var.m();
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, sn1Var1113);
                                tl8.P(akd.x, uu5Var, scbVarM1113);
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF1112);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1113));
                                uu5Var.r(true);
                                sr9Var3 = sr9Var4;
                                t5hVar3 = t5hVar4;
                                gt5Var3 = gt5Var4;
                                io0Var2 = io0Var3;
                            } else {
                                str2 = str;
                                uu5Var.b0();
                                i23 = i2;
                                io0Var2 = io0Var;
                                sr9Var3 = sr9Var2;
                                t5hVar3 = t5hVar2;
                                gt5Var3 = gt5Var2;
                                i24 = i12;
                                z4 = z2;
                                i25 = i3;
                            }
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: if1
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i6 |= 12582912;
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var1114 = sn1.c;
                            int iHashCode1114 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF1113 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM1114 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var1114);
                            tl8.P(akd.x, uu5Var, scbVarM1114);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1113);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1114));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 196608;
                    z2 = z;
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var1115 = sn1.c;
                            int iHashCode1115 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF1114 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM1115 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var1115);
                            tl8.P(akd.x, uu5Var, scbVarM1115);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1114);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1115));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var1116 = sn1.c;
                        int iHashCode1116 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF1115 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM1116 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var1116);
                        tl8.P(akd.x, uu5Var, scbVarM1116);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1115);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1116));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 24576;
                i12 = i;
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var1117 = sn1.c;
                            int iHashCode1117 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF1116 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM1117 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var1117);
                            tl8.P(akd.x, uu5Var, scbVarM1117);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1116);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1117));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var1118 = sn1.c;
                        int iHashCode1118 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF1117 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM1118 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var1118);
                        tl8.P(akd.x, uu5Var, scbVarM1118);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1117);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1118));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var1119 = sn1.c;
                        int iHashCode1119 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF1118 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM1119 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var1119);
                        tl8.P(akd.x, uu5Var, scbVarM1119);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1118);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1119));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var11110 = sn1.c;
                    int iHashCode11110 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF1119 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM11110 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var11110);
                    tl8.P(akd.x, uu5Var, scbVarM11110);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1119);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11110));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 3072;
            gt5Var2 = gt5Var;
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    i12 = i;
                    if (uu5Var.e(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var11111 = sn1.c;
                            int iHashCode11111 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF11110 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM11111 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var11111);
                            tl8.P(akd.x, uu5Var, scbVarM11111);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF11110);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11111));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var11112 = sn1.c;
                        int iHashCode11112 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF11111 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM11112 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var11112);
                        tl8.P(akd.x, uu5Var, scbVarM11112);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11111);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11112));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var11113 = sn1.c;
                        int iHashCode11113 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF11112 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM11113 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var11113);
                        tl8.P(akd.x, uu5Var, scbVarM11113);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11112);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11113));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var11114 = sn1.c;
                    int iHashCode11114 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF11113 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM11114 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var11114);
                    tl8.P(akd.x, uu5Var, scbVarM11114);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11113);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11114));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i;
            i14 = i5 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var11115 = sn1.c;
                        int iHashCode11115 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF11114 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM11115 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var11115);
                        tl8.P(akd.x, uu5Var, scbVarM11115);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11114);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11115));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var11116 = sn1.c;
                    int iHashCode11116 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF11115 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM11116 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var11116);
                    tl8.P(akd.x, uu5Var, scbVarM11116);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11115);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11116));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            i16 = i5 & 64;
            i17 = 1572864;
            if (i16 != 0) {
                i6 |= i17;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.e(i2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            i18 = i5 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var11117 = sn1.c;
                    int iHashCode11117 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF11116 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM11117 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var11117);
                    tl8.P(akd.x, uu5Var, scbVarM11117);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11116);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11117));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var11118 = sn1.c;
                int iHashCode11118 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF11117 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM11118 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var11118);
                tl8.P(akd.x, uu5Var, scbVarM11118);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF11117);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11118));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 384;
        t5hVar2 = t5hVar;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & 3072) == 0) {
                gt5Var2 = gt5Var;
                if (uu5Var.i(gt5Var2)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i6 |= i10;
            }
            i11 = i5 & 16;
            if (i11 != 0) {
                if ((i4 & 24576) == 0) {
                    i12 = i;
                    if (uu5Var.e(i12)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i6 |= i13;
                }
                i14 = i5 & 32;
                if (i14 != 0) {
                    if ((196608 & i4) == 0) {
                        z2 = z;
                        if (uu5Var.h(z2)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 64;
                    i17 = 1572864;
                    if (i16 != 0) {
                        i6 |= i17;
                    } else if ((i4 & 1572864) == 0) {
                        if (uu5Var.e(i2)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 128;
                    if (i18 != 0) {
                        if ((i4 & 12582912) == 0) {
                            if (uu5Var.e(i3)) {
                                i19 = 8388608;
                            } else {
                                i19 = 4194304;
                            }
                            i6 |= i19;
                        }
                        i20 = i6 | 100663296;
                        i21 = i5 & 512;
                        if (i21 != 0) {
                            i20 = i6 | 905969664;
                        } else if ((805306368 & i4) == 0) {
                            if ((1073741824 & i4) == 0) {
                                zI = uu5Var.g(io0Var);
                            } else {
                                zI = uu5Var.i(io0Var);
                            }
                            if (zI) {
                                i22 = 536870912;
                            } else {
                                i22 = 268435456;
                            }
                            i20 |= i22;
                        }
                        if ((i20 & 306783379) != 306783378) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (uu5Var.Y(i20 & 1, z3)) {
                            if (i26 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i7 != 0) {
                                t5hVar4 = t5h.d;
                            } else {
                                t5hVar4 = t5hVar2;
                            }
                            if (i9 != 0) {
                                gt5Var4 = null;
                            } else {
                                gt5Var4 = gt5Var2;
                            }
                            if (i11 != 0) {
                                i24 = 1;
                            } else {
                                i24 = i12;
                            }
                            if (i14 != 0) {
                                z4 = true;
                            } else {
                                z4 = z2;
                            }
                            if (i16 != 0) {
                                i23 = Integer.MAX_VALUE;
                            } else {
                                i23 = i2;
                            }
                            if (i18 != 0) {
                                i25 = 1;
                            } else {
                                i25 = i3;
                            }
                            if (i21 != 0) {
                                io0Var3 = null;
                            } else {
                                io0Var3 = io0Var;
                            }
                            v76.j0(i25, i23);
                            if (uu5Var.k(o7e.a) == null) {
                                w46.o();
                                return;
                            }
                            uu5Var.i0(357055103);
                            uu5Var.r(false);
                            fn5Var = (fn5) uu5Var.k(x13.g);
                            pd8Var = (pd8) uu5Var.k(x13.k);
                            executor = (Executor) uu5Var.k(of1.a);
                            if (executor == null) {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-2125363537);
                                uu5Var.r(false);
                            }
                            if (gt5Var4 == null) {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            } else {
                                str2 = str;
                                sr9Var4 = sr9Var4;
                                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                            }
                            sn1 sn1Var11119 = sn1.c;
                            int iHashCode11119 = Long.hashCode(uu5Var.U);
                            sr9 sr9VarF11118 = v7h.f0(uu5Var, sr9VarV0);
                            scb scbVarM11119 = uu5Var.m();
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, sn1Var11119);
                            tl8.P(akd.x, uu5Var, scbVarM11119);
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF11118);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11119));
                            uu5Var.r(true);
                            sr9Var3 = sr9Var4;
                            t5hVar3 = t5hVar4;
                            gt5Var3 = gt5Var4;
                            io0Var2 = io0Var3;
                        } else {
                            str2 = str;
                            uu5Var.b0();
                            i23 = i2;
                            io0Var2 = io0Var;
                            sr9Var3 = sr9Var2;
                            t5hVar3 = t5hVar2;
                            gt5Var3 = gt5Var2;
                            i24 = i12;
                            z4 = z2;
                            i25 = i3;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: if1
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i6 |= 12582912;
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var111110 = sn1.c;
                        int iHashCode111110 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF11119 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM111110 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var111110);
                        tl8.P(akd.x, uu5Var, scbVarM111110);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11119);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111110));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 196608;
                z2 = z;
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var111111 = sn1.c;
                        int iHashCode111111 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF111110 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM111111 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var111111);
                        tl8.P(akd.x, uu5Var, scbVarM111111);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111110);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111111));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var111112 = sn1.c;
                    int iHashCode111112 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF111111 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM111112 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var111112);
                    tl8.P(akd.x, uu5Var, scbVarM111112);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111111);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111112));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 24576;
            i12 = i;
            i14 = i5 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var111113 = sn1.c;
                        int iHashCode111113 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF111112 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM111113 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var111113);
                        tl8.P(akd.x, uu5Var, scbVarM111113);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111112);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111113));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var111114 = sn1.c;
                    int iHashCode111114 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF111113 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM111114 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var111114);
                    tl8.P(akd.x, uu5Var, scbVarM111114);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111113);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111114));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            i16 = i5 & 64;
            i17 = 1572864;
            if (i16 != 0) {
                i6 |= i17;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.e(i2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            i18 = i5 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var111115 = sn1.c;
                    int iHashCode111115 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF111114 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM111115 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var111115);
                    tl8.P(akd.x, uu5Var, scbVarM111115);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111114);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111115));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var111116 = sn1.c;
                int iHashCode111116 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF111115 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM111116 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var111116);
                tl8.P(akd.x, uu5Var, scbVarM111116);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF111115);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111116));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 3072;
        gt5Var2 = gt5Var;
        i11 = i5 & 16;
        if (i11 != 0) {
            if ((i4 & 24576) == 0) {
                i12 = i;
                if (uu5Var.e(i12)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i6 |= i13;
            }
            i14 = i5 & 32;
            if (i14 != 0) {
                if ((196608 & i4) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 64;
                i17 = 1572864;
                if (i16 != 0) {
                    i6 |= i17;
                } else if ((i4 & 1572864) == 0) {
                    if (uu5Var.e(i2)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 128;
                if (i18 != 0) {
                    if ((i4 & 12582912) == 0) {
                        if (uu5Var.e(i3)) {
                            i19 = 8388608;
                        } else {
                            i19 = 4194304;
                        }
                        i6 |= i19;
                    }
                    i20 = i6 | 100663296;
                    i21 = i5 & 512;
                    if (i21 != 0) {
                        i20 = i6 | 905969664;
                    } else if ((805306368 & i4) == 0) {
                        if ((1073741824 & i4) == 0) {
                            zI = uu5Var.g(io0Var);
                        } else {
                            zI = uu5Var.i(io0Var);
                        }
                        if (zI) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 |= i22;
                    }
                    if ((i20 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i20 & 1, z3)) {
                        if (i26 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i7 != 0) {
                            t5hVar4 = t5h.d;
                        } else {
                            t5hVar4 = t5hVar2;
                        }
                        if (i9 != 0) {
                            gt5Var4 = null;
                        } else {
                            gt5Var4 = gt5Var2;
                        }
                        if (i11 != 0) {
                            i24 = 1;
                        } else {
                            i24 = i12;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        if (i16 != 0) {
                            i23 = Integer.MAX_VALUE;
                        } else {
                            i23 = i2;
                        }
                        if (i18 != 0) {
                            i25 = 1;
                        } else {
                            i25 = i3;
                        }
                        if (i21 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        v76.j0(i25, i23);
                        if (uu5Var.k(o7e.a) == null) {
                            w46.o();
                            return;
                        }
                        uu5Var.i0(357055103);
                        uu5Var.r(false);
                        fn5Var = (fn5) uu5Var.k(x13.g);
                        pd8Var = (pd8) uu5Var.k(x13.k);
                        executor = (Executor) uu5Var.k(of1.a);
                        if (executor == null) {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2125363537);
                            uu5Var.r(false);
                        }
                        if (gt5Var4 == null) {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        } else {
                            str2 = str;
                            sr9Var4 = sr9Var4;
                            sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                        }
                        sn1 sn1Var111117 = sn1.c;
                        int iHashCode111117 = Long.hashCode(uu5Var.U);
                        sr9 sr9VarF111116 = v7h.f0(uu5Var, sr9VarV0);
                        scb scbVarM111117 = uu5Var.m();
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, sn1Var111117);
                        tl8.P(akd.x, uu5Var, scbVarM111117);
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111116);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111117));
                        uu5Var.r(true);
                        sr9Var3 = sr9Var4;
                        t5hVar3 = t5hVar4;
                        gt5Var3 = gt5Var4;
                        io0Var2 = io0Var3;
                    } else {
                        str2 = str;
                        uu5Var.b0();
                        i23 = i2;
                        io0Var2 = io0Var;
                        sr9Var3 = sr9Var2;
                        t5hVar3 = t5hVar2;
                        gt5Var3 = gt5Var2;
                        i24 = i12;
                        z4 = z2;
                        i25 = i3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: if1
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                                return woi.a;
                            }
                        };
                    }
                }
                i6 |= 12582912;
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var111118 = sn1.c;
                    int iHashCode111118 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF111117 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM111118 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var111118);
                    tl8.P(akd.x, uu5Var, scbVarM111118);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111117);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111118));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 196608;
            z2 = z;
            i16 = i5 & 64;
            i17 = 1572864;
            if (i16 != 0) {
                i6 |= i17;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.e(i2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            i18 = i5 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var111119 = sn1.c;
                    int iHashCode111119 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF111118 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM111119 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var111119);
                    tl8.P(akd.x, uu5Var, scbVarM111119);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111118);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111119));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var1111110 = sn1.c;
                int iHashCode1111110 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF111119 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM1111110 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var1111110);
                tl8.P(akd.x, uu5Var, scbVarM1111110);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF111119);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111110));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 24576;
        i12 = i;
        i14 = i5 & 32;
        if (i14 != 0) {
            if ((196608 & i4) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i6 |= i15;
            }
            i16 = i5 & 64;
            i17 = 1572864;
            if (i16 != 0) {
                i6 |= i17;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.e(i2)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            i18 = i5 & 128;
            if (i18 != 0) {
                if ((i4 & 12582912) == 0) {
                    if (uu5Var.e(i3)) {
                        i19 = 8388608;
                    } else {
                        i19 = 4194304;
                    }
                    i6 |= i19;
                }
                i20 = i6 | 100663296;
                i21 = i5 & 512;
                if (i21 != 0) {
                    i20 = i6 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    if ((1073741824 & i4) == 0) {
                        zI = uu5Var.g(io0Var);
                    } else {
                        zI = uu5Var.i(io0Var);
                    }
                    if (zI) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 |= i22;
                }
                if ((i20 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i20 & 1, z3)) {
                    if (i26 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i7 != 0) {
                        t5hVar4 = t5h.d;
                    } else {
                        t5hVar4 = t5hVar2;
                    }
                    if (i9 != 0) {
                        gt5Var4 = null;
                    } else {
                        gt5Var4 = gt5Var2;
                    }
                    if (i11 != 0) {
                        i24 = 1;
                    } else {
                        i24 = i12;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z2;
                    }
                    if (i16 != 0) {
                        i23 = Integer.MAX_VALUE;
                    } else {
                        i23 = i2;
                    }
                    if (i18 != 0) {
                        i25 = 1;
                    } else {
                        i25 = i3;
                    }
                    if (i21 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    v76.j0(i25, i23);
                    if (uu5Var.k(o7e.a) == null) {
                        w46.o();
                        return;
                    }
                    uu5Var.i0(357055103);
                    uu5Var.r(false);
                    fn5Var = (fn5) uu5Var.k(x13.g);
                    pd8Var = (pd8) uu5Var.k(x13.k);
                    executor = (Executor) uu5Var.k(of1.a);
                    if (executor == null) {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-2125363537);
                        uu5Var.r(false);
                    }
                    if (gt5Var4 == null) {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    } else {
                        str2 = str;
                        sr9Var4 = sr9Var4;
                        sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                    }
                    sn1 sn1Var1111111 = sn1.c;
                    int iHashCode1111111 = Long.hashCode(uu5Var.U);
                    sr9 sr9VarF1111110 = v7h.f0(uu5Var, sr9VarV0);
                    scb scbVarM1111111 = uu5Var.m();
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, sn1Var1111111);
                    tl8.P(akd.x, uu5Var, scbVarM1111111);
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1111110);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111111));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var4;
                    t5hVar3 = t5hVar4;
                    gt5Var3 = gt5Var4;
                    io0Var2 = io0Var3;
                } else {
                    str2 = str;
                    uu5Var.b0();
                    i23 = i2;
                    io0Var2 = io0Var;
                    sr9Var3 = sr9Var2;
                    t5hVar3 = t5hVar2;
                    gt5Var3 = gt5Var2;
                    i24 = i12;
                    z4 = z2;
                    i25 = i3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: if1
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                            return woi.a;
                        }
                    };
                }
            }
            i6 |= 12582912;
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var1111112 = sn1.c;
                int iHashCode1111112 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF1111111 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM1111112 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var1111112);
                tl8.P(akd.x, uu5Var, scbVarM1111112);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111111);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111112));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 196608;
        z2 = z;
        i16 = i5 & 64;
        i17 = 1572864;
        if (i16 != 0) {
            i6 |= i17;
        } else if ((i4 & 1572864) == 0) {
            if (uu5Var.e(i2)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        i18 = i5 & 128;
        if (i18 != 0) {
            if ((i4 & 12582912) == 0) {
                if (uu5Var.e(i3)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i6 |= i19;
            }
            i20 = i6 | 100663296;
            i21 = i5 & 512;
            if (i21 != 0) {
                i20 = i6 | 905969664;
            } else if ((805306368 & i4) == 0) {
                if ((1073741824 & i4) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 |= i22;
            }
            if ((i20 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i20 & 1, z3)) {
                if (i26 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    t5hVar4 = t5h.d;
                } else {
                    t5hVar4 = t5hVar2;
                }
                if (i9 != 0) {
                    gt5Var4 = null;
                } else {
                    gt5Var4 = gt5Var2;
                }
                if (i11 != 0) {
                    i24 = 1;
                } else {
                    i24 = i12;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                if (i16 != 0) {
                    i23 = Integer.MAX_VALUE;
                } else {
                    i23 = i2;
                }
                if (i18 != 0) {
                    i25 = 1;
                } else {
                    i25 = i3;
                }
                if (i21 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                v76.j0(i25, i23);
                if (uu5Var.k(o7e.a) == null) {
                    w46.o();
                    return;
                }
                uu5Var.i0(357055103);
                uu5Var.r(false);
                fn5Var = (fn5) uu5Var.k(x13.g);
                pd8Var = (pd8) uu5Var.k(x13.k);
                executor = (Executor) uu5Var.k(of1.a);
                if (executor == null) {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2125363537);
                    uu5Var.r(false);
                }
                if (gt5Var4 == null) {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                } else {
                    str2 = str;
                    sr9Var4 = sr9Var4;
                    sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
                }
                sn1 sn1Var1111113 = sn1.c;
                int iHashCode1111113 = Long.hashCode(uu5Var.U);
                sr9 sr9VarF1111112 = v7h.f0(uu5Var, sr9VarV0);
                scb scbVarM1111113 = uu5Var.m();
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, sn1Var1111113);
                tl8.P(akd.x, uu5Var, scbVarM1111113);
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111112);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111113));
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                t5hVar3 = t5hVar4;
                gt5Var3 = gt5Var4;
                io0Var2 = io0Var3;
            } else {
                str2 = str;
                uu5Var.b0();
                i23 = i2;
                io0Var2 = io0Var;
                sr9Var3 = sr9Var2;
                t5hVar3 = t5hVar2;
                gt5Var3 = gt5Var2;
                i24 = i12;
                z4 = z2;
                i25 = i3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: if1
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                        return woi.a;
                    }
                };
            }
        }
        i6 |= 12582912;
        i20 = i6 | 100663296;
        i21 = i5 & 512;
        if (i21 != 0) {
            i20 = i6 | 905969664;
        } else if ((805306368 & i4) == 0) {
            if ((1073741824 & i4) == 0) {
                zI = uu5Var.g(io0Var);
            } else {
                zI = uu5Var.i(io0Var);
            }
            if (zI) {
                i22 = 536870912;
            } else {
                i22 = 268435456;
            }
            i20 |= i22;
        }
        if ((i20 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i20 & 1, z3)) {
            if (i26 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i7 != 0) {
                t5hVar4 = t5h.d;
            } else {
                t5hVar4 = t5hVar2;
            }
            if (i9 != 0) {
                gt5Var4 = null;
            } else {
                gt5Var4 = gt5Var2;
            }
            if (i11 != 0) {
                i24 = 1;
            } else {
                i24 = i12;
            }
            if (i14 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            if (i16 != 0) {
                i23 = Integer.MAX_VALUE;
            } else {
                i23 = i2;
            }
            if (i18 != 0) {
                i25 = 1;
            } else {
                i25 = i3;
            }
            if (i21 != 0) {
                io0Var3 = null;
            } else {
                io0Var3 = io0Var;
            }
            v76.j0(i25, i23);
            if (uu5Var.k(o7e.a) == null) {
                w46.o();
                return;
            }
            uu5Var.i0(357055103);
            uu5Var.r(false);
            fn5Var = (fn5) uu5Var.k(x13.g);
            pd8Var = (pd8) uu5Var.k(x13.k);
            executor = (Executor) uu5Var.k(of1.a);
            if (executor == null) {
                uu5Var.i0(-2125363537);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2125363537);
                uu5Var.r(false);
            }
            if (gt5Var4 == null) {
                str2 = str;
                sr9Var4 = sr9Var4;
                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
            } else {
                str2 = str;
                sr9Var4 = sr9Var4;
                sr9VarV0 = V0(sr9Var4, new b40(str2), t5hVar4, gt5Var4, i24, z4, i23, i25, fn5Var, pd8Var, null, null, null, io0Var3);
            }
            sn1 sn1Var1111114 = sn1.c;
            int iHashCode1111114 = Long.hashCode(uu5Var.U);
            sr9 sr9VarF1111113 = v7h.f0(uu5Var, sr9VarV0);
            scb scbVarM1111114 = uu5Var.m();
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, sn1Var1111114);
            tl8.P(akd.x, uu5Var, scbVarM1111114);
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1111113);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111114));
            uu5Var.r(true);
            sr9Var3 = sr9Var4;
            t5hVar3 = t5hVar4;
            gt5Var3 = gt5Var4;
            io0Var2 = io0Var3;
        } else {
            str2 = str;
            uu5Var.b0();
            i23 = i2;
            io0Var2 = io0Var;
            sr9Var3 = sr9Var2;
            t5hVar3 = t5hVar2;
            gt5Var3 = gt5Var2;
            i24 = i12;
            z4 = z2;
            i25 = i3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: if1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    leg.I(str2, sr9Var3, t5hVar3, gt5Var3, i24, z4, i23, i25, io0Var2, (uu5) obj, nal.K(i4 | 1), i5);
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 I0(float f2, float f3, float f4, float f5, sr9 sr9Var) {
        return sr9Var.K(new n1b(f2, f3, f4, f5));
    }

    public static final void J(final lg5 lg5Var, final long j, uu5 uu5Var, final int i) {
        uu5Var.k0(-1353562852);
        int i2 = (uu5Var.g(lg5Var) ? 4 : 2) | i | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            Object obj2 = objT;
            if (objT == obj) {
                ew ewVarA = hw.a();
                ewVarA.n(1);
                uu5Var.t0(ewVarA);
                obj2 = ewVarA;
            }
            Object obj3 = (ew) obj2;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = gzf.a(new qs7(lg5Var, (byte) 13));
                uu5Var.t0(objT2);
            }
            Object objB = b00.b(((Number) ((d5g) objT2).getValue()).floatValue(), jn4.i0(3, uu5Var), null, null, uu5Var, 0, 28);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objT3 = uu5Var.T();
            if (z || objT3 == obj) {
                objT3 = new pn6(lg5Var, (byte) 21);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarP = ttf.p(a8e.a(pr9.q, (gt5) objT3), 16.0f);
            boolean zG = (i3 == 4) | uu5Var.g(objB) | ((i2 & 112) == 32) | uu5Var.i(obj3);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj) {
                objT4 = new rid((byte) 2, j, lg5Var, objB, obj3);
                uu5Var.t0(objT4);
            }
            bn1.a(sr9VarP, (gt5) objT4, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(j, i) { // from class: ohc
                public final /* synthetic */ long t;

                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(1);
                    leg.J(this.q, this.t, (uu5) obj4, iK);
                    return woi.a;
                }
            };
        }
    }

    public static sr9 J0(sr9 sr9Var, float f2, float f3, float f4, float f5, int i) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i & 8) != 0) {
            f5 = 0.0f;
        }
        return I0(f2, f3, f4, f5, sr9Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [e4a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r31v0, types: [e4a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r48v0, types: [uu5] */
    public static final void K(final sr9 sr9Var, final b40 b40Var, final gt5 gt5Var, final boolean z, final Map map, final t5h t5hVar, final int i, final boolean z2, final int i2, final int i3, final fn5 fn5Var, final pd8 pd8Var, final gt5 gt5Var2, final io0 io0Var, uu5 uu5Var, final int i4, final int i5) {
        int i6;
        int i7;
        pd8 pd8Var2;
        final z4h z4hVar;
        et5 et5Var;
        k3b k3bVar;
        gt5 gt5Var3;
        ?? r0;
        Object rwVar;
        boolean z3;
        boolean z4;
        Object obj;
        uu5Var.k0(-467347399);
        if ((i4 & 6) == 0) {
            i6 = (uu5Var.g(sr9Var) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= uu5Var.g(b40Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= (32768 & i4) == 0 ? uu5Var.g(map) : uu5Var.i(map) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= uu5Var.g(t5hVar) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= uu5Var.e(i) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= uu5Var.h(z2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= uu5Var.e(i2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= uu5Var.e(i3) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | ((i5 & 8) == 0 ? uu5Var.g(fn5Var) : uu5Var.i(fn5Var) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            pd8Var2 = pd8Var;
            i7 |= uu5Var.g(pd8Var2) ? 32 : 16;
        } else {
            pd8Var2 = pd8Var;
        }
        int i8 = i6;
        if ((i5 & 384) == 0) {
            i7 |= (i5 & 512) == 0 ? uu5Var.g(null) : uu5Var.i(null) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= (i5 & 4096) == 0 ? uu5Var.g(null) : uu5Var.i(null) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= (i5 & 262144) == 0 ? uu5Var.g(io0Var) : uu5Var.i(io0Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i8 & 1, ((i8 & 306783379) == 306783378 && (i7 & 74899) == 74898) ? false : true)) {
            boolean zF = bki.F(b40Var);
            jy1 jy1Var = a13.a;
            if (zF) {
                uu5Var.i0(1538266667);
                boolean z5 = (i8 & 112) == 32;
                Object objT = uu5Var.T();
                Object obj2 = objT;
                if (z5 || objT == jy1Var) {
                    z4h z4hVar2 = new z4h(b40Var);
                    uu5Var.t0(z4hVar2);
                    obj2 = z4hVar2;
                }
                z4hVar = (z4h) obj2;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1538332324);
                uu5Var.r(false);
                z4hVar = null;
            }
            if (bki.F(b40Var)) {
                uu5Var.i0(1538530539);
                boolean zG = ((i8 & 112) == 32) | uu5Var.g(z4hVar);
                Object objT2 = uu5Var.T();
                Object obj3 = objT2;
                if (zG || objT2 == jy1Var) {
                    e5 e5Var = new e5(z4hVar, b40Var, (byte) 26);
                    uu5Var.t0(e5Var);
                    obj3 = e5Var;
                }
                et5Var = (et5) obj3;
                uu5Var.r(false);
            } else {
                uu5Var.i0(1538627817);
                boolean z6 = (i8 & 112) == 32;
                Object objT3 = uu5Var.T();
                Object obj4 = objT3;
                if (z6 || objT3 == jy1Var) {
                    qi qiVar = new qi((Object) b40Var, (byte) 14);
                    uu5Var.t0(qiVar);
                    obj4 = qiVar;
                }
                et5Var = (et5) obj4;
                uu5Var.r(false);
            }
            et5 et5Var2 = et5Var;
            if (z) {
                k3bVar = e40.c(b40Var, map);
                gt5Var3 = null;
            } else {
                k3bVar = new k3b(null, null);
                gt5Var3 = null;
            }
            List list = (List) k3bVar.q;
            List list2 = (List) k3bVar.t;
            if (z) {
                uu5Var.i0(1538943924);
                Object objT4 = uu5Var.T();
                Object obj5 = objT4;
                if (objT4 == jy1Var) {
                    f4b f4bVarB = tl8.B(gt5Var3);
                    uu5Var.t0(f4bVarB);
                    obj5 = f4bVarB;
                }
                uu5Var.r(false);
                r0 = (e4a) obj5;
            } else {
                uu5Var.i0(1539031684);
                uu5Var.r(false);
                r0 = gt5Var3;
            }
            if (z) {
                uu5Var.i0(1539124933);
                boolean zG2 = uu5Var.g(r0);
                Object objT5 = uu5Var.T();
                Object obj6 = objT5;
                if (zG2 || objT5 == jy1Var) {
                    d6 d6Var = new d6(r0, (byte) 13);
                    uu5Var.t0(d6Var);
                    obj6 = d6Var;
                }
                uu5Var.r(false);
                gt5Var3 = (gt5) obj6;
            } else {
                uu5Var.i0(1539196356);
                uu5Var.r(false);
            }
            int i9 = (i8 >> 3) & 14;
            ?? r31 = r0;
            of1.a(b40Var, t5hVar, fn5Var, pd8Var2, list, z2, uu5Var);
            b40 b40Var2 = (b40) et5Var2.b();
            boolean zI = uu5Var.i(z4hVar) | ((i8 & 896) == 256);
            Object objT6 = uu5Var.T();
            Object obj7 = objT6;
            if (zI || objT6 == jy1Var) {
                kf1 kf1Var = new kf1(z4hVar, gt5Var, (byte) 0);
                uu5Var.t0(kf1Var);
                obj7 = kf1Var;
            }
            byte b2 = 16;
            sr9 sr9VarV0 = V0(sr9Var, b40Var2, t5hVar, (gt5) obj7, i, z2, i2, i3, fn5Var, pd8Var, list, gt5Var3, gt5Var2, io0Var);
            if (z) {
                uu5Var.i0(1540682745);
                boolean zI2 = uu5Var.i(z4hVar);
                Object objT7 = uu5Var.T();
                Object obj8 = objT7;
                if (zI2 || objT7 == jy1Var) {
                    final byte b3 = 1;
                    et5 et5Var3 = new et5() { // from class: lf1
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            boolean zEquals = false;
                            z4h z4hVar3 = z4hVar;
                            switch (b4) {
                                case 0:
                                    if (z4hVar3 != null) {
                                        b40 b40Var3 = z4hVar3.b;
                                        u4h u4hVar = (u4h) z4hVar3.a.getValue();
                                        zEquals = b40Var3.equals(u4hVar != null ? u4hVar.a.a : null);
                                    }
                                    break;
                                default:
                                    if (z4hVar3 != null) {
                                        b40 b40Var4 = z4hVar3.b;
                                        u4h u4hVar2 = (u4h) z4hVar3.a.getValue();
                                        zEquals = b40Var4.equals(u4hVar2 != null ? u4hVar2.a.a : null);
                                    }
                                    break;
                            }
                            return Boolean.valueOf(zEquals);
                        }
                    };
                    uu5Var.t0(et5Var3);
                    obj8 = et5Var3;
                }
                et5 et5Var4 = (et5) obj8;
                boolean zG3 = uu5Var.g(r31);
                Object objT8 = uu5Var.T();
                Object obj9 = objT8;
                if (zG3 || objT8 == jy1Var) {
                    rd rdVar = new rd(r31, b2);
                    uu5Var.t0(rdVar);
                    obj9 = rdVar;
                }
                rwVar = new rw(et5Var4, (et5) obj9, (byte) 1);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1540505983);
                boolean zI3 = uu5Var.i(z4hVar);
                Object objT9 = uu5Var.T();
                if (zI3 || objT9 == jy1Var) {
                    z4 = false;
                    final boolean z7 = false ? 1 : 0;
                    et5 et5Var5 = new et5() { // from class: lf1
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = z7;
                            boolean zEquals = false;
                            z4h z4hVar3 = z4hVar;
                            switch (b4) {
                                case 0:
                                    if (z4hVar3 != null) {
                                        b40 b40Var3 = z4hVar3.b;
                                        u4h u4hVar = (u4h) z4hVar3.a.getValue();
                                        zEquals = b40Var3.equals(u4hVar != null ? u4hVar.a.a : null);
                                    }
                                    break;
                                default:
                                    if (z4hVar3 != null) {
                                        b40 b40Var4 = z4hVar3.b;
                                        u4h u4hVar2 = (u4h) z4hVar3.a.getValue();
                                        zEquals = b40Var4.equals(u4hVar2 != null ? u4hVar2.a.a : null);
                                    }
                                    break;
                            }
                            return Boolean.valueOf(zEquals);
                        }
                    };
                    uu5Var.t0(et5Var5);
                    obj = et5Var5;
                } else {
                    z4 = false;
                    obj = objT9;
                }
                rwVar = new ew7((et5) obj);
                uu5Var.r(z4);
            }
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarV0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, rwVar);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (z4hVar == null) {
                uu5Var.i0(-267395923);
                z3 = false;
            } else {
                z3 = false;
                uu5Var.i0(-1117004332);
                z4hVar.a(8, uu5Var);
            }
            uu5Var.r(z3);
            if (list2 == null) {
                uu5Var.i0(-267345145);
            } else {
                uu5Var.i0(-267345144);
                e40.a(b40Var, list2, uu5Var, i9);
            }
            uu5Var.r(z3);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: hf1
                @Override // defpackage.ut5
                public final Object p(Object obj10, Object obj11) {
                    ((Integer) obj11).getClass();
                    int iK = nal.K(i4 | 1);
                    int iK2 = nal.K(i5);
                    leg.K(sr9Var, b40Var, gt5Var, z, map, t5hVar, i, z2, i2, i3, fn5Var, pd8Var, gt5Var2, io0Var, (uu5) obj10, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0062 A[EDGE_INSN: B:104:0x0062->B:20:0x0062 BREAK  A[LOOP:2: B:15:0x0047->B:18:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[LOOP:2: B:15:0x0047->B:18:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x011b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x018d  */
    public static iu1 K0(pa6 pa6Var) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        int i3;
        String string2;
        pa6 pa6Var2 = pa6Var;
        int size = pa6Var2.size();
        int i4 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iP = -1;
        int iP2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iP3 = -1;
        int iP4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i4 < size) {
            String strL = i53.l(pa6Var2, i4);
            String strN = i53.n(pa6Var2, i4);
            if (strL.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strN;
                }
                i = 0;
                while (i < strN.length()) {
                    length = strN.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strN.length();
                            break;
                        }
                        i2 = size;
                        if (!xcg.L0("=,;", strN.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    string = xcg.y1(strN.substring(i, length2)).toString();
                    if (length2 != strN.length() || strN.charAt(length2) == ',' || strN.charAt(length2) == ';') {
                        i3 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = mhk.a;
                        int length4 = strN.length();
                        while (true) {
                            if (length3 < length4) {
                                char cCharAt = strN.charAt(length3);
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    break;
                                }
                                length3++;
                            } else {
                                length3 = strN.length();
                                break;
                            }
                        }
                        if (length3 >= strN.length() || strN.charAt(length3) != '\"') {
                            int length5 = strN.length();
                            int length6 = length3;
                            while (true) {
                                if (length6 >= length5) {
                                    length6 = strN.length();
                                    break;
                                }
                                int i5 = length5;
                                if (xcg.L0(",;", strN.charAt(length6))) {
                                    break;
                                }
                                length6++;
                                length5 = i5;
                            }
                            int i6 = length6;
                            string2 = xcg.y1(strN.substring(length3, length6)).toString();
                            i3 = i6;
                        } else {
                            int i7 = length3 + 1;
                            int iT0 = xcg.T0(strN, '\"', i7, 4);
                            string2 = strN.substring(i7, iT0);
                            i3 = iT0 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        i = i3;
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        i = i3;
                        z3 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iP = mhk.p(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iP2 = mhk.p(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            i = i3;
                            z4 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            i = i3;
                            z5 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            i = i3;
                            z6 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iP3 = mhk.p(Integer.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iP4 = mhk.p(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            i = i3;
                            z7 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            i = i3;
                            z8 = true;
                        } else {
                            i = i3;
                            if ("immutable".equalsIgnoreCase(string)) {
                                z9 = true;
                            }
                        }
                        i = i3;
                    }
                    size = i2;
                }
                i4++;
                pa6Var2 = pa6Var;
                size = size;
            } else {
                if (strL.equalsIgnoreCase("Pragma")) {
                }
                i4++;
                pa6Var2 = pa6Var;
                size = size;
            }
            z = false;
            i = 0;
            while (i < strN.length()) {
                length = strN.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = size;
                        length2 = strN.length();
                        break;
                    }
                    i2 = size;
                    if (!xcg.L0("=,;", strN.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i2;
                }
                string = xcg.y1(strN.substring(i, length2)).toString();
                if (length2 != strN.length()) {
                    i3 = length2 + 1;
                    string2 = null;
                } else {
                    i3 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    i = i3;
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    i = i3;
                    z3 = true;
                } else {
                    if ("max-age".equalsIgnoreCase(string)) {
                        iP = mhk.p(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iP2 = mhk.p(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        i = i3;
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        i = i3;
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        i = i3;
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iP3 = mhk.p(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iP4 = mhk.p(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        i = i3;
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        i = i3;
                        z8 = true;
                    } else {
                        i = i3;
                        if ("immutable".equalsIgnoreCase(string)) {
                            z9 = true;
                        }
                    }
                    i = i3;
                }
                size = i2;
            }
            i4++;
            pa6Var2 = pa6Var;
            size = size;
        }
        return new iu1(z2, z3, iP, iP2, z4, z5, z6, iP3, iP4, z7, z8, z9, !z ? null : str);
    }

    public static s1b L(int i, float f2) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        float f3 = (i & 2) == 0 ? 4.0f : 0.0f;
        return new s1b(f2, f3, f2, f3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object L0(ja3 ja3Var, gt5 gt5Var, tgd tgdVar) {
        mm3 mm3Var;
        ky1 ky1Var;
        tgd tgdVar2;
        Object obj;
        if (ja3Var instanceof mm3) {
            mm3Var = (mm3) ja3Var;
            int i = mm3Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mm3Var.z = i - Integer.MIN_VALUE;
            } else {
                mm3Var = new mm3(ja3Var);
            }
        } else {
            mm3Var = new mm3(ja3Var);
        }
        Object obj2 = mm3Var.y;
        int i2 = mm3Var.z;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            ky1 ky1Var2 = ky1.u;
            mm3Var.v = tgdVar;
            mm3Var.w = (ojg) gt5Var;
            mm3Var.x = ky1Var2;
            mm3Var.z = 1;
            yb3 yb3VarW = v7h.W(tgdVar, mm3Var);
            if (yb3VarW != jc3Var) {
                ky1Var = ky1Var2;
                obj2 = yb3VarW;
                tgdVar2 = tgdVar;
                obj = gt5Var;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj2);
                return obj2;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ky1Var = mm3Var.x;
        Object obj3 = (gt5) mm3Var.w;
        tgdVar2 = mm3Var.v;
        d26.N(obj2);
        obj = obj3;
        ky1Var.getClass();
        yb3 yb3VarG = i53.G(ky1Var, (yb3) obj2);
        n93 n93Var = new n93((byte) 7, ja3Var2, tgdVar2, obj);
        mm3Var.v = null;
        mm3Var.w = null;
        mm3Var.x = null;
        mm3Var.z = 2;
        Object objT = i53.T(yb3VarG, n93Var, mm3Var);
        return objT == jc3Var ? jc3Var : objT;
    }

    public static s1b M(float f2, float f3, float f4, float f5, int i) {
        if ((i & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i & 2) != 0) {
            f3 = 0.0f;
        }
        if ((i & 4) != 0) {
            f4 = 0.0f;
        }
        if ((i & 8) != 0) {
            f5 = 0.0f;
        }
        return new s1b(f2, f3, f4, f5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object M0(ja3 ja3Var, ut5 ut5Var, tgd tgdVar, boolean z, boolean z2) {
        nm3 nm3Var;
        boolean z3;
        ut5 ut5Var2;
        tgd tgdVar2;
        boolean z4;
        if (ja3Var instanceof nm3) {
            nm3Var = (nm3) ja3Var;
            int i = nm3Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                nm3Var.A = i - Integer.MIN_VALUE;
            } else {
                nm3Var = new nm3(ja3Var);
            }
        } else {
            nm3Var = new nm3(ja3Var);
        }
        Object obj = nm3Var.z;
        int i2 = nm3Var.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            nm3Var.v = tgdVar;
            nm3Var.w = (ojg) ut5Var;
            nm3Var.x = z;
            nm3Var.y = z2;
            nm3Var.A = 1;
            yb3 yb3VarW = v7h.W(tgdVar, nm3Var);
            if (yb3VarW != jc3Var) {
                z3 = z;
                ut5Var2 = ut5Var;
                tgdVar2 = tgdVar;
                z4 = z2;
                obj = yb3VarW;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z5 = nm3Var.y;
        boolean z6 = nm3Var.x;
        ut5 ut5Var3 = (ut5) nm3Var.w;
        tgd tgdVar3 = nm3Var.v;
        d26.N(obj);
        z4 = z5;
        z3 = z6;
        ut5Var2 = ut5Var3;
        tgdVar2 = tgdVar3;
        qm3 qm3Var = new qm3((ja3) null, ut5Var2, tgdVar2, z3, z4);
        nm3Var.v = null;
        nm3Var.w = null;
        nm3Var.A = 2;
        Object objT = i53.T((yb3) obj, qm3Var, nm3Var);
        return objT == jc3Var ? jc3Var : objT;
    }

    public static final void N(lm7 lm7Var, Object obj, int i, Object obj2, uu5 uu5Var, int i2) {
        uu5Var.k0(1439843069);
        int i3 = (uu5Var.g(lm7Var) ? 4 : 2) | i2 | (uu5Var.g(obj) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.g(obj2) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            ((ckd) obj).b(obj2, ul8.N(980966366, new yy2((Object) lm7Var, i, obj2, (byte) 5), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2(lm7Var, obj, i, obj2, i2);
        }
    }

    public static sr9 N0(sr9 sr9Var, boolean z, whc whcVar, boolean z2, et5 et5Var, int i) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        return sr9Var.K(new nhc(z, et5Var, z2, whcVar, mhc.c));
    }

    public static Object O(nfl nflVar) throws InterruptedException {
        ual.o("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            ds.r("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        if (nflVar.i()) {
            return a1(nflVar);
        }
        exi exiVar = new exi();
        Executor executor = lyg.b;
        nflVar.d(executor, exiVar);
        nflVar.c(executor, exiVar);
        nflVar.a(executor, exiVar);
        ((CountDownLatch) exiVar.t).await();
        return a1(nflVar);
    }

    public static final whc O0(uu5 uu5Var) {
        Object[] objArr = new Object[0];
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new n9a((byte) 13);
            uu5Var.t0(objT);
        }
        return (whc) bf3.Y(objArr, whc.b, (et5) objT, uu5Var, 384);
    }

    public static Object P(nfl nflVar, long j) throws TimeoutException {
        ual.o("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            ds.r("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        ual.q("Task must not be null", nflVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ual.q("TimeUnit must not be null", timeUnit);
        if (nflVar.i()) {
            return a1(nflVar);
        }
        exi exiVar = new exi();
        Executor executor = lyg.b;
        nflVar.d(executor, exiVar);
        nflVar.c(executor, exiVar);
        nflVar.a(executor, exiVar);
        if (((CountDownLatch) exiVar.t).await(j, timeUnit)) {
            return a1(nflVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static final float P0(long j, float f2, w04 w04Var) {
        if (e6h.a(j, qt.M(Float.NaN, 0L))) {
            return f2;
        }
        long jB = e6h.b(j);
        if (f6h.a(jB, 4294967296L)) {
            return w04Var.W0(j);
        }
        if (f6h.a(jB, 8589934592L)) {
            return e6h.c(j) * f2;
        }
        return Float.NaN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v8, types: [byte[], java.io.Serializable] */
    public static final Serializable Q(up6 up6Var, la3 la3Var) {
        bq6 bq6Var;
        eki ekiVarC;
        if (la3Var instanceof bq6) {
            bq6Var = (bq6) la3Var;
            int i = bq6Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                bq6Var.w = i - Integer.MIN_VALUE;
            } else {
                bq6Var = new bq6(la3Var);
            }
        } else {
            bq6Var = new bq6(la3Var);
        }
        Object objA = bq6Var.v;
        int i2 = bq6Var.w;
        if (i2 == 0) {
            d26.N(objA);
            ln6 ln6VarN = up6Var.N();
            kg2 kg2VarA = r1d.a(byte[].class);
            try {
                ekiVarC = r1d.c(byte[].class);
            } catch (Throwable unused) {
                ekiVarC = null;
            }
            aki akiVar = new aki(kg2VarA, false, ekiVarC);
            bq6Var.w = 1;
            objA = ln6VarN.a(akiVar, bq6Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        if (objA != null) {
            return (byte[]) objA;
        }
        vbd.s("null cannot be cast to non-null type kotlin.ByteArray");
        return null;
    }

    public static final float Q0(long j, float f2, w04 w04Var) {
        float fC;
        long jB = e6h.b(j);
        if (f6h.a(jB, 4294967296L)) {
            if (w04Var.r0() <= 1.05d) {
                return w04Var.W0(j);
            }
            fC = e6h.c(j) / e6h.c(w04Var.b0(f2));
        } else {
            if (!f6h.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = e6h.c(j);
        }
        return fC * f2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R(up6 up6Var, la3 la3Var) {
        cq6 cq6Var;
        eki ekiVarC;
        if (la3Var instanceof cq6) {
            cq6Var = (cq6) la3Var;
            int i = cq6Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                cq6Var.w = i - Integer.MIN_VALUE;
            } else {
                cq6Var = new cq6(la3Var);
            }
        } else {
            cq6Var = new cq6(la3Var);
        }
        Object objA = cq6Var.v;
        int i2 = cq6Var.w;
        if (i2 == 0) {
            d26.N(objA);
            ln6 ln6VarN = up6Var.N();
            kg2 kg2VarA = r1d.a(zs1.class);
            try {
                ekiVarC = r1d.c(zs1.class);
            } catch (Throwable unused) {
                ekiVarC = null;
            }
            aki akiVar = new aki(kg2VarA, false, ekiVarC);
            cq6Var.w = 1;
            objA = ln6VarN.a(akiVar, cq6Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        if (objA != null) {
            return (zs1) objA;
        }
        vbd.s("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    public static final int R0(int i, kd8 kd8Var) {
        if (i != 4) {
            if (i != 5) {
                if (i == 1) {
                    return 0;
                }
                if (i == 2) {
                    return 1;
                }
                if (i != 3 && i != 0) {
                    ds.r("Invalid TextDirection.");
                    return 0;
                }
                int iD = q6e.D(kd8Var.a);
                if (iD == 0 || iD != 1) {
                }
            }
            return 3;
        }
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object S(up6 up6Var, Charset charset, la3 la3Var) {
        dq6 dq6Var;
        eki ekiVarC;
        CharsetDecoder charsetDecoder;
        if (la3Var instanceof dq6) {
            dq6Var = (dq6) la3Var;
            int i = dq6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dq6Var.x = i - Integer.MIN_VALUE;
            } else {
                dq6Var = new dq6(la3Var);
            }
        } else {
            dq6Var = new dq6(la3Var);
        }
        Object objA = dq6Var.w;
        int i2 = dq6Var.x;
        if (i2 == 0) {
            d26.N(objA);
            Charset charsetM = ul8.m(up6Var);
            if (charsetM != null) {
                charset = charsetM;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            ln6 ln6VarN = up6Var.N();
            kg2 kg2VarA = r1d.a(m1g.class);
            try {
                ekiVarC = r1d.c(m1g.class);
            } catch (Throwable unused) {
                ekiVarC = null;
            }
            aki akiVar = new aki(kg2VarA, false, ekiVarC);
            dq6Var.v = charsetDecoderNewDecoder;
            dq6Var.x = 1;
            objA = ln6VarN.a(akiVar, dq6Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = dq6Var.v;
            d26.N(objA);
        }
        if (objA != null) {
            charsetDecoder.getClass();
            return dq4.i(charsetDecoder, (m1g) objA);
        }
        vbd.s("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }

    public static final void S0(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(rn3.Y(j)), i, i2, 33);
        }
    }

    public static final float T(q1b q1bVar, eh7 eh7Var) {
        return eh7Var == eh7.q ? q1bVar.c(eh7Var) : q1bVar.b(eh7Var);
    }

    public static final void T0(Spannable spannable, long j, w04 w04Var, int i, int i2) {
        long jB = e6h.b(j);
        if (f6h.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(ul8.R(w04Var.W0(j)), false), i, i2, 33);
        } else if (f6h.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(e6h.c(j)), i, i2, 33);
        }
    }

    public static final float U(q1b q1bVar, eh7 eh7Var) {
        return eh7Var == eh7.q ? q1bVar.b(eh7Var) : q1bVar.c(eh7Var);
    }

    public static String U0(int i, int i2, String str) {
        str.getClass();
        return str + ":" + i + ":" + i2;
    }

    public static nfl V(Executor executor, Callable callable) {
        ual.q("Executor must not be null", executor);
        nfl nflVar = new nfl();
        executor.execute(new nz3(nflVar, callable, false, (byte) 17));
        return nflVar;
    }

    public static final sr9 V0(sr9 sr9Var, b40 b40Var, t5h t5hVar, gt5 gt5Var, int i, boolean z, int i2, int i3, fn5 fn5Var, pd8 pd8Var, List list, gt5 gt5Var2, gt5 gt5Var3, io0 io0Var) {
        return sr9Var.K(pr9.q).K(new azg(b40Var, t5hVar, fn5Var, pd8Var, gt5Var, i, z, i2, i3, list, gt5Var2, io0Var, gt5Var3));
    }

    public static k3b W(String str) {
        oa8 oa8VarB0;
        str.getClass();
        gu3 gu3Var = gu3.a;
        Integer numValueOf = null;
        if (gu3.s(str)) {
            return new k3b(null, null);
        }
        try {
            o37 o37VarE = gu3.E(str);
            if (o37VarE != null) {
                of5 of5Var = vah.b;
                oa8VarB0 = rn3.b0(o37VarE, bf3.o());
            } else {
                oa8VarB0 = null;
            }
        } catch (Exception unused) {
        }
        Integer numValueOf2 = oa8VarB0 != null ? Integer.valueOf(oa8VarB0.q.getHour()) : null;
        if (oa8VarB0 != null) {
            DayOfWeek dayOfWeek = oa8VarB0.q.getDayOfWeek();
            dayOfWeek.getClass();
            pu3 pu3Var = (pu3) pu3.t.get(dayOfWeek.getValue() - 1);
            if (pu3Var != null) {
                int iOrdinal = (pu3Var.ordinal() + 1) % 7;
                numValueOf = Integer.valueOf(iOrdinal + ((((iOrdinal ^ 7) & ((-iOrdinal) | iOrdinal)) >> 31) & 7));
            }
        }
        return new k3b(numValueOf2, numValueOf);
    }

    public static final String W0(byte[] bArr) {
        return ze0.V0(bArr, "", new n3((byte) 24), 30);
    }

    public static c30 X(c30 c30Var, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f2 = ((Number) c30Var.t.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f3 = ((f30) c30Var.u).a;
        }
        return new c30(c30Var.q, Float.valueOf(f2), new f30(f3), c30Var.v, c30Var.w, c30Var.x);
    }

    public static void X0(String str, Throwable th, String str2, boolean z) {
        String strConcat;
        vc7 vc7Var = ef8.b;
        if (z) {
            strConcat = cg5.n("W: ", str2, ": ", th != null ? th.getMessage() : null);
        } else {
            strConcat = "W: ".concat(str2);
        }
        f0(nie.t, str, strConcat, th);
    }

    public static c30 Y(c30 c30Var, Object obj, int i) {
        if ((i & 1) != 0) {
            obj = c30Var.t.getValue();
        }
        return new c30(c30Var.q, obj, v7h.P(c30Var.u), c30Var.v, (i & 8) != 0 ? c30Var.w : Long.MIN_VALUE, c30Var.x);
    }

    public static nfl Y0(List list) {
        if (list == null || list.isEmpty()) {
            return l0(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((nfl) it.next()) == null) {
                vbd.s("null tasks are not accepted");
                return null;
            }
        }
        nfl nflVar = new nfl();
        gnk gnkVar = new gnk(list.size(), nflVar);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            nfl nflVar2 = (nfl) it2.next();
            y74 y74Var = lyg.b;
            nflVar2.d(y74Var, gnkVar);
            nflVar2.c(y74Var, gnkVar);
            nflVar2.a(y74Var, gnkVar);
        }
        return nflVar;
    }

    public static nfl Z0(nfl... nflVarArr) {
        if (nflVarArr.length == 0) {
            return l0(Collections.EMPTY_LIST);
        }
        List listAsList = Arrays.asList(nflVarArr);
        return (listAsList == null || listAsList.isEmpty()) ? l0(Collections.EMPTY_LIST) : Y0(listAsList).f(lyg.a, new b0l(listAsList, (byte) 6));
    }

    public static final rg5 a0(rg5 rg5Var) {
        return rg5Var instanceof l5g ? rg5Var : b0(rg5Var, f, g);
    }

    public static Object a1(nfl nflVar) throws ExecutionException {
        if (nflVar.j()) {
            return nflVar.h();
        }
        if (nflVar.d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(nflVar.g());
    }

    public static final rd4 b0(rg5 rg5Var, gt5 gt5Var, ut5 ut5Var) {
        if (rg5Var instanceof rd4) {
            rd4 rd4Var = (rd4) rg5Var;
            if (rd4Var.t == gt5Var && rd4Var.u == ut5Var) {
                return rd4Var;
            }
        }
        return new rd4(rg5Var, gt5Var, ut5Var);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    public static void b1(k2l k2lVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        h2l h2lVar = k2lVar.A;
        Cursor cursor = null;
        try {
            cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
            try {
                try {
                    boolean zMoveToFirst = cursorQuery.moveToFirst();
                    cursorQuery.close();
                    if (!zMoveToFirst) {
                        sQLiteDatabase.execSQL(str2);
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    h2lVar.c(str, e, "Error querying for table");
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        try {
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("SELECT * FROM ");
            sb.append(str);
            sb.append(" LIMIT 0");
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
            try {
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                for (String str4 : str3.split(",")) {
                    if (!hashSet.remove(str4)) {
                        StringBuilder sb2 = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                        sb2.append("Table ");
                        sb2.append(str);
                        sb2.append(" is missing required column: ");
                        sb2.append(str4);
                        throw new SQLiteException(sb2.toString());
                    }
                }
                if (strArr != null) {
                    for (int i = 0; i < strArr.length; i += 2) {
                        if (!hashSet.remove(strArr[i])) {
                            sQLiteDatabase.execSQL(strArr[i + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    return;
                }
                h2lVar.c(str, TextUtils.join(", ", hashSet), "Table has extra columns. table, columns");
            } catch (Throwable th4) {
                cursorRawQuery.close();
                throw th4;
            }
        } catch (SQLiteException e4) {
            k2lVar.x.b("Failed to verify columns on table that was just created", str);
            throw e4;
        }
    }

    public static final void c0(ph4 ph4Var, ew ewVar, b1d b1dVar, long j, float f2, ef0 ef0Var) {
        ewVar.l();
        ewVar.j(0.0f, 0.0f);
        float fY0 = ph4Var.y0(10.0f);
        float f3 = ef0Var.b;
        ewVar.i((fY0 * f3) / 2.0f, ph4Var.y0(5.0f) * f3);
        ewVar.i(ph4Var.y0(10.0f) * f3, 0.0f);
        float fMin = Math.min(b1dVar.c - b1dVar.a, b1dVar.d - b1dVar.b) / 2.0f;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (b1dVar.d() >> 32)) + fMin) - ((ph4Var.y0(10.0f) * f3) / 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (b1dVar.d() & 4294967295L)) - ph4Var.y0(2.5f);
        ewVar.o((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
        float fY1 = ef0Var.a - ph4Var.y0(2.5f);
        long jQ0 = ph4Var.Q0();
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            ((p26) ai2VarE0.t).z(fY1, jQ0);
            ph4.d1(ph4Var, ewVar, j, f2, new gdg(ph4Var.y0(2.5f), 0.0f, 0, 0, null, 30), 48);
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    public static void c1(k2l k2lVar, SQLiteDatabase sQLiteDatabase) {
        h2l h2lVar = k2lVar.A;
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            h2lVar.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            h2lVar.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            h2lVar.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        h2lVar.a("Failed to turn on database write permission for owner");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0084 -> B:28:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d0(defpackage.bjd r7, defpackage.la3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.km3
            if (r0 == 0) goto L13
            r0 = r8
            km3 r0 = (defpackage.km3) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            km3 r0 = new km3
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.x
            int r1 = r0.y
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L31
            if (r1 != r4) goto L2b
            java.util.Iterator r7 = r0.w
            bjd r1 = r0.v
            defpackage.d26.N(r8)
            goto L85
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r3
        L31:
            defpackage.d26.N(r8)
            pw7 r8 = defpackage.bn1.w()
            java.lang.String r1 = "SELECT name FROM sqlite_master WHERE type = 'trigger'"
            jjd r1 = r7.f0(r1)
        L3e:
            boolean r5 = r1.Z()     // Catch: java.lang.Throwable -> L88
            if (r5 == 0) goto L4c
            java.lang.String r5 = r1.L(r2)     // Catch: java.lang.Throwable -> L88
            r8.add(r5)     // Catch: java.lang.Throwable -> L88
            goto L3e
        L4c:
            defpackage.bv3.l(r1, r3)
            pw7 r8 = defpackage.bn1.n(r8)
            java.util.ListIterator r8 = r8.listIterator(r2)
            r6 = r8
            r8 = r7
            r7 = r6
        L5a:
            boolean r1 = r7.hasNext()
            woi r3 = defpackage.woi.a
            if (r1 == 0) goto L87
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r5 = "room_fts_content_sync_"
            boolean r5 = defpackage.edg.E0(r1, r5, r2)
            if (r5 == 0) goto L5a
            java.lang.String r5 = "DROP TRIGGER IF EXISTS "
            java.lang.String r1 = r5.concat(r1)
            r0.v = r8
            r0.w = r7
            r0.y = r4
            defpackage.ick.Q(r8, r1)
            jc3 r1 = defpackage.jc3.q
            if (r3 != r1) goto L84
            return r1
        L84:
            r1 = r8
        L85:
            r8 = r1
            goto L5a
        L87:
            return r3
        L88:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L8a
        L8a:
            r8 = move-exception
            defpackage.bv3.l(r1, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.leg.d0(bjd, la3):java.lang.Object");
    }

    public static final b1d e0(rr9 rr9Var, boolean z, boolean z2) {
        if (!rr9Var.q.F) {
            return b1d.e;
        }
        if (z) {
            return rn3.P(rr9Var, 8).N1();
        }
        gca gcaVarP = rn3.P(rr9Var, 8);
        return i53.t(gcaVarP).W(gcaVarP, z2);
    }

    public static void f0(nie nieVar, String str, String str2, Throwable th) {
        gf8 gf8Var = ef8.c;
        if (gf8Var.a.a.compareTo(nieVar) <= 0) {
            str2.getClass();
            for (ze8 ze8Var : gf8Var.a.b) {
                ze8Var.getClass();
                ze8Var.a(nieVar, str2, str, th);
            }
        }
    }

    public static void g0(String str, String str2, Throwable th) {
        vc7 vc7Var = ef8.b;
        f0(nie.u, str, "E: " + str2, th);
    }

    public static final Object h0(anb anbVar, String str, la3 la3Var) {
        Object objA = anbVar.a(str, new n4i((byte) 7), la3Var);
        return objA == jc3.q ? objA : woi.a;
    }

    public static final int i0(View view, int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i3 = i2;
            }
            i2++;
            Object objC = e77.C(view);
            view = objC instanceof View ? (View) objC : null;
        }
        return i3;
    }

    public static final View j0(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(i0(view, R.id.view_tree_lifecycle_owner), i0(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i = 0;
        View view3 = view2;
        while (view != null) {
            if (i == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (n0(view) == null) {
                i++;
                Object objC = e77.C(view);
                View view4 = view2;
                view2 = view;
                view = objC instanceof View ? (View) objC : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static nfl k0(Exception exc) {
        nfl nflVar = new nfl();
        nflVar.n(exc);
        return nflVar;
    }

    public static nfl l0(Object obj) {
        nfl nflVar = new nfl();
        nflVar.l(obj);
        return nflVar;
    }

    public static final synchronized LinkedHashMap m0(y9e y9eVar) {
        LinkedHashMap linkedHashMap;
        Map mapA0;
        y9eVar.getClass();
        String strY0 = y0(y9eVar, "");
        Set<String> setH = ((u54) y9eVar.t).h(strY0);
        int iQ = kk8.Q(rl2.t0(setH, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        linkedHashMap = new LinkedHashMap(iQ);
        for (String str : setH) {
            String str2 = (String) xcg.m1(str, new String[]{strY0}, 6).get(1);
            JSONObject jSONObjectM = ((u54) y9eVar.t).m(str);
            if (jSONObjectM != null) {
                JSONObject jSONObject = jSONObjectM.getJSONObject("attributes");
                jSONObject.getClass();
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                mapA0 = jk8.a0(new hgi(d9e.O(itKeys), new tof((Object) jSONObject, (byte) 7)));
            } else {
                mapA0 = np4.q;
            }
            linkedHashMap.put(str2, mapA0);
        }
        return linkedHashMap;
    }

    public static final x03 n0(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (x03) weakReference.get();
        }
        return null;
    }

    public static Object o0(Future future) {
        Object obj;
        if (!future.isDone()) {
            ds.r(i53.C("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final Object p0(kv6 kv6Var, w25 w25Var) {
        Object obj = kv6Var.p.a.get(w25Var);
        if (obj != null) {
            return obj;
        }
        Object obj2 = kv6Var.r.e.a.get(w25Var);
        return obj2 == null ? w25Var.q : obj2;
    }

    public static final Object q0(yra yraVar, w25 w25Var) {
        Object obj = yraVar.i.a.get(w25Var);
        return obj == null ? w25Var.q : obj;
    }

    public static final boolean r0(t5h t5hVar) {
        pjb pjbVar;
        kkb kkbVar = t5hVar.c;
        vo4 vo4Var = (kkbVar == null || (pjbVar = kkbVar.b) == null) ? null : new vo4(pjbVar.b);
        boolean z = false;
        if (vo4Var != null && vo4Var.a == 1) {
            z = true;
        }
        return !z;
    }

    public static final shd s0(sa9 sa9Var) {
        Object objO = sa9Var.O();
        if (objO instanceof shd) {
            return (shd) objO;
        }
        return null;
    }

    public static final float t0(shd shdVar) {
        if (shdVar != null) {
            return shdVar.a;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u0(nh4 nh4Var) {
        if (((rr9) nh4Var).q.F) {
            rn3.P(nh4Var, 1).y1();
        }
    }

    public static final void v0(b8e b8eVar) {
        rn3.S(b8eVar).H();
    }

    public static final boolean w0(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = fArr[6];
        float f9 = fArr[7];
        float f10 = fArr[8];
        float f11 = fArr[9];
        float f12 = fArr[10];
        float f13 = fArr[11];
        float f14 = fArr[12];
        float f15 = fArr[13];
        float f16 = fArr[14];
        float f17 = fArr[15];
        float f18 = (f2 * f7) - (f3 * f6);
        float f19 = (f2 * f8) - (f4 * f6);
        float f20 = (f2 * f9) - (f5 * f6);
        float f21 = (f3 * f8) - (f4 * f7);
        float f22 = (f3 * f9) - (f5 * f7);
        float f23 = (f4 * f9) - (f5 * f8);
        float f24 = (f10 * f15) - (f11 * f14);
        float f25 = (f10 * f16) - (f12 * f14);
        float f26 = (f10 * f17) - (f13 * f14);
        float f27 = (f11 * f16) - (f12 * f15);
        float f28 = (f11 * f17) - (f13 * f15);
        float f29 = (f12 * f17) - (f13 * f16);
        float f30 = (f23 * f24) + (((f21 * f26) + ((f20 * f27) + ((f18 * f29) - (f19 * f28)))) - (f22 * f25));
        if (f30 != 0.0f) {
            float f31 = 1.0f / f30;
            fArr2[0] = lra.D(f9, f27, (f7 * f29) - (f8 * f28), f31);
            fArr2[1] = cg5.a(f5, f27, (f4 * f28) + ((-f3) * f29), f31);
            fArr2[2] = lra.D(f17, f21, (f15 * f23) - (f16 * f22), f31);
            fArr2[3] = cg5.a(f13, f21, (f12 * f22) + ((-f11) * f23), f31);
            float f32 = -f6;
            fArr2[4] = cg5.a(f9, f25, (f8 * f26) + (f32 * f29), f31);
            fArr2[5] = lra.D(f5, f25, (f29 * f2) - (f4 * f26), f31);
            float f33 = -f14;
            fArr2[6] = cg5.a(f17, f19, (f16 * f20) + (f33 * f23), f31);
            fArr2[7] = lra.D(f13, f19, (f10 * f23) - (f12 * f20), f31);
            fArr2[8] = lra.D(f9, f24, (f6 * f28) - (f7 * f26), f31);
            fArr2[9] = cg5.a(f5, f24, (f26 * f3) + ((-f2) * f28), f31);
            fArr2[10] = lra.D(f17, f18, (f14 * f22) - (f15 * f20), f31);
            fArr2[11] = cg5.a(f13, f18, (f20 * f11) + ((-f10) * f22), f31);
            fArr2[12] = cg5.a(f8, f24, (f7 * f25) + (f32 * f27), f31);
            fArr2[13] = lra.D(f4, f24, (f2 * f27) - (f3 * f25), f31);
            fArr2[14] = cg5.a(f16, f18, (f15 * f19) + (f33 * f21), f31);
            fArr2[15] = lra.D(f12, f18, (f10 * f21) - (f11 * f19), f31);
        }
        return !(f30 == 0.0f);
    }

    public static boolean x0(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static final String y0(y9e y9eVar, String str) {
        y9eVar.getClass();
        str.getClass();
        return ((String) ((cvg) y9eVar.u).getValue()) + '.' + str;
    }

    public static void z0(String str) {
        gjb gjbVar = gjb.a;
        String strConcat = "[RoomDB] ".concat(str);
        qe3 qe3Var = ((od5) gjb.b.getValue()).a;
        ((eg3) qe3Var.o.t).b(new oe3(qe3Var, System.currentTimeMillis() - qe3Var.d, strConcat));
    }

    @Override // defpackage.jv3
    public abstract byte A();

    @Override // defpackage.h13
    public final double B(i9e i9eVar, int i) {
        i9eVar.getClass();
        return F();
    }

    @Override // defpackage.jv3
    public abstract short C();

    @Override // defpackage.jv3
    public float D() {
        Z();
        throw null;
    }

    @Override // defpackage.h13
    public final long E(i9e i9eVar, int i) {
        i9eVar.getClass();
        return w();
    }

    @Override // defpackage.jv3
    public double F() {
        Z();
        throw null;
    }

    public final void Z() {
        throw new o9e(r1d.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.h13
    public void a(i9e i9eVar) {
        i9eVar.getClass();
    }

    @Override // defpackage.jv3
    public h13 c(i9e i9eVar) {
        i9eVar.getClass();
        return this;
    }

    @Override // defpackage.h13
    public final jv3 f(xqb xqbVar, int i) {
        return r(xqbVar.j(i));
    }

    @Override // defpackage.jv3
    public boolean h() {
        Z();
        throw null;
    }

    @Override // defpackage.jv3
    public char i() {
        Z();
        throw null;
    }

    @Override // defpackage.h13
    public final float j(i9e i9eVar, int i) {
        i9eVar.getClass();
        return D();
    }

    @Override // defpackage.h13
    public final char l(xqb xqbVar, int i) {
        return i();
    }

    @Override // defpackage.h13
    public final byte n(xqb xqbVar, int i) {
        return A();
    }

    @Override // defpackage.h13
    public final String o(i9e i9eVar, int i) {
        i9eVar.getClass();
        return u();
    }

    @Override // defpackage.jv3
    public abstract int p();

    @Override // defpackage.h13
    public final short q(xqb xqbVar, int i) {
        return C();
    }

    @Override // defpackage.jv3
    public jv3 r(i9e i9eVar) {
        i9eVar.getClass();
        return this;
    }

    @Override // defpackage.h13
    public Object s(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        return e(id7Var);
    }

    @Override // defpackage.h13
    public final int t(i9e i9eVar, int i) {
        i9eVar.getClass();
        return p();
    }

    @Override // defpackage.jv3
    public String u() {
        Z();
        throw null;
    }

    @Override // defpackage.jv3
    public int v(i9e i9eVar) {
        i9eVar.getClass();
        Z();
        throw null;
    }

    @Override // defpackage.jv3
    public abstract long w();

    @Override // defpackage.jv3
    public boolean x() {
        return true;
    }

    @Override // defpackage.h13
    public final Object y(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        if (id7Var.e().c() || x()) {
            return e(id7Var);
        }
        return null;
    }

    @Override // defpackage.h13
    public final boolean z(i9e i9eVar, int i) {
        i9eVar.getClass();
        return h();
    }
}
