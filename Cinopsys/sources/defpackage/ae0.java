package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;

/* JADX INFO: loaded from: classes.dex */
public class ae0 implements de0, qt1, xb3, kfg, aod, fr4 {
    public final /* synthetic */ byte q;

    public ae0(Context context) {
        this.q = (byte) 16;
        tl8.B(Boolean.FALSE);
    }

    public static gt3 f(gt5 gt5Var) {
        ft3 ft3Var = new ft3(new vc0((byte) 0));
        gt5Var.j(ft3Var);
        return new gt3(ft3Var.build(), (byte) 0);
    }

    public static void g(Context context) {
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.a("drive_backup_catch_up");
        gckVarE.a("drive_backup_catch_up_follow_up");
    }

    public static bu0 h(String str) {
        if (str == null || !edg.E0(str, "cinopsys-avatar:", false)) {
            return null;
        }
        List listL1 = xcg.l1(xcg.f1(str, "cinopsys-avatar:"), new char[]{'.'}, 6);
        ArrayList arrayList = new ArrayList(rl2.t0(listL1, 10));
        Iterator it = listL1.iterator();
        while (it.hasNext()) {
            Integer numH0 = edg.H0((String) it.next());
            if (numH0 == null) {
                return null;
            }
            arrayList.add(numH0);
        }
        if (arrayList.size() != 7) {
            return null;
        }
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int iIntValue2 = ((Number) arrayList.get(1)).intValue();
        int iIntValue3 = ((Number) arrayList.get(2)).intValue();
        int iIntValue4 = ((Number) arrayList.get(3)).intValue();
        int iIntValue5 = ((Number) arrayList.get(4)).intValue();
        int iIntValue6 = ((Number) arrayList.get(5)).intValue();
        bu0 bu0Var = new bu0(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, ((Number) arrayList.get(6)).intValue() == 1);
        if (iIntValue < 0 || iIntValue >= 60 || iIntValue2 < 0 || iIntValue2 >= 10) {
            return null;
        }
        int length = bu0.m.length;
        if (iIntValue3 < 0 || iIntValue3 >= length) {
            return null;
        }
        int length2 = bu0.o.length;
        if (iIntValue4 < 0 || iIntValue4 >= length2) {
            return null;
        }
        int length3 = bu0.p.length;
        if (iIntValue5 < 0 || iIntValue5 >= length3 || iIntValue6 < 0 || iIntValue6 >= 6) {
            return null;
        }
        return bu0Var;
    }

    public static uv1 i(String str) {
        Object next;
        ws4 ws4Var = uv1.x;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((uv1) next).q.equals(str));
        uv1 uv1Var = (uv1) next;
        return uv1Var == null ? uv1.u : uv1Var;
    }

    public static fq3 k(Date date, Date date2) {
        int i = pq3.b;
        long j = pq3.a;
        date2.getClass();
        if (date == null) {
            return new fq3(true, true);
        }
        boolean z = new Date().getTime() - date2.getTime() <= uk4.d(j);
        if (!z) {
            date2 = new Date();
        }
        return new fq3(date.after(date2), z);
    }

    public static bu0 n(eqc eqcVar, boolean z, Integer num, int i) {
        int iIntValue;
        List list = bu0.h;
        Integer num2 = (i & 64) != 0 ? null : 0;
        int iIntValue2 = num.intValue();
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            List list2 = bu0.h;
            iIntValue = ((Number) list2.get(eqcVar.c(list2.size()))).intValue();
        }
        return new bu0(iIntValue2, iIntValue, eqcVar.c(bu0.m.length), eqcVar.c(bu0.o.length), eqcVar.c(bu0.p.length), eqcVar.c(6), z);
    }

    public static void o(Context context, i41 i41Var, x05 x05Var) {
        long j;
        context.getClass();
        i41Var.getClass();
        int iOrdinal = i41Var.ordinal();
        if (iOrdinal == 0) {
            j = 1;
        } else if (iOrdinal == 1) {
            j = 7;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            j = 30;
        }
        f63 f63Var = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
        mcb mcbVar = new mcb(DriveBackupWorker.class, j, TimeUnit.DAYS);
        mcbVar.c.j = f63Var;
        ncb ncbVar = (ncb) ((mcb) mcbVar.g(1L, TimeUnit.HOURS)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("drive_backup", x05Var, ncbVar);
        ef8 ef8Var = DriveBackupWorker.j;
        x05Var.toString();
        ef8Var.getClass();
    }

    public static void p(int i, Context context, String str) {
        ef8 ef8Var = DriveBackupWorker.j;
        long j = (i & 2) != 0 ? 6L : 0L;
        String str2 = (i & 4) != 0 ? "drive_backup_catch_up" : str;
        lpa lpaVar = new lpa(DriveBackupWorker.class);
        lpaVar.c.j = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
        mpa mpaVar = (mpa) ((lpa) ((lpa) lpaVar.g(j, TimeUnit.HOURS)).a(str2)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d(str2, y05.t, mpaVar);
        DriveBackupWorker.j.getClass();
    }

    public static v42 q(int i) {
        ws4 ws4Var = v42.x;
        if (i >= 0 && i < 17) {
            return (v42) ws4Var.get(i);
        }
        if (18 <= i && i < 31) {
            return (v42) ws4Var.get(i - 1);
        }
        ds.i(tb2.k(i, "Category #", " is not defined."));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.aod
    public final wv7 b(int i, int i2, CharSequence charSequence) {
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        char cCharAt;
        boolean z3;
        int i6 = -1;
        boolean z4 = true;
        for (int i7 = i - 1; i7 >= i2; i7--) {
            char cCharAt2 = charSequence.charAt(i7);
            if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < 'a' || cCharAt2 > 'z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 >= 128 || cCharAt2 == '!' || cCharAt2 == '-' || cCharAt2 == '/' || cCharAt2 == '=' || cCharAt2 == '?' || cCharAt2 == '*' || cCharAt2 == '+'))) {
                switch (cCharAt2) {
                    default:
                        switch (cCharAt2) {
                            default:
                                switch (cCharAt2) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        break;
                                    default:
                                        if (cCharAt2 == '.' && !z4) {
                                            z4 = true;
                                        }
                                        break;
                                }
                            case '^':
                            case '_':
                            case '`':
                                i6 = i7;
                                z4 = false;
                                continue;
                        }
                    case '#':
                    case '$':
                    case '%':
                    case '&':
                    case '\'':
                        i6 = i7;
                        z4 = false;
                        continue;
                }
                if (i6 != -1) {
                    return null;
                }
                i3 = i + 1;
                z = false;
                z2 = true;
                i4 = -1;
                i5 = -1;
                while (i3 < charSequence.length()) {
                    cCharAt = charSequence.charAt(i3);
                    if (z2) {
                        if ((cCharAt >= 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < '0' || cCharAt > '9') && cCharAt < 128))) {
                            if (i4 != -1 || i4 > i5) {
                                i5 = -1;
                            }
                            if (i5 == -1) {
                                return null;
                            }
                            return new wv7(yv7.t, i6, i5 + 1);
                        }
                        z2 = false;
                        z3 = true;
                    } else if (cCharAt == '.') {
                        if (z) {
                            if (i4 != -1) {
                                i5 = -1;
                            } else {
                                i5 = -1;
                            }
                            if (i5 == -1) {
                                return null;
                            }
                            return new wv7(yv7.t, i6, i5 + 1);
                        }
                        z2 = true;
                        if (i4 == -1) {
                            z3 = z;
                            i3 = i5;
                            i4 = i3;
                        } else {
                            i3 = i5;
                            i4 = i4;
                            z3 = z;
                        }
                    } else if (cCharAt == '-') {
                        i3 = i5;
                        i4 = i4;
                        z3 = false;
                    } else {
                        if ((cCharAt >= 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < '0' || cCharAt > '9') && cCharAt < 128))) {
                            if (i4 != -1) {
                                i5 = -1;
                            } else {
                                i5 = -1;
                            }
                            if (i5 == -1) {
                                return null;
                            }
                            return new wv7(yv7.t, i6, i5 + 1);
                        }
                        z3 = true;
                    }
                    i3++;
                    z = z3;
                    i4 = i4;
                    i5 = i3;
                }
                if (i4 != -1) {
                    i5 = -1;
                } else {
                    i5 = -1;
                }
                if (i5 == -1) {
                    return null;
                }
                return new wv7(yv7.t, i6, i5 + 1);
            }
            i6 = i7;
            z4 = false;
            continue;
        }
        if (i6 != -1) {
            return null;
        }
        i3 = i + 1;
        z = false;
        z2 = true;
        i4 = -1;
        i5 = -1;
        while (i3 < charSequence.length()) {
            cCharAt = charSequence.charAt(i3);
            if (z2) {
                if (cCharAt >= 'A') {
                    if (i4 != -1) {
                        i5 = -1;
                    } else {
                        i5 = -1;
                    }
                    if (i5 == -1) {
                        return null;
                    }
                    return new wv7(yv7.t, i6, i5 + 1);
                }
                if (i4 != -1) {
                    i5 = -1;
                } else {
                    i5 = -1;
                }
                if (i5 == -1) {
                    return null;
                }
                return new wv7(yv7.t, i6, i5 + 1);
                z2 = false;
                z3 = true;
            } else if (cCharAt == '.') {
                if (z) {
                    if (i4 != -1) {
                        i5 = -1;
                    } else {
                        i5 = -1;
                    }
                    if (i5 == -1) {
                        return null;
                    }
                    return new wv7(yv7.t, i6, i5 + 1);
                }
                z2 = true;
                if (i4 == -1) {
                    z3 = z;
                    i3 = i5;
                    i4 = i3;
                } else {
                    i3 = i5;
                    i4 = i4;
                    z3 = z;
                }
            } else if (cCharAt == '-') {
                i3 = i5;
                i4 = i4;
                z3 = false;
            } else {
                if (cCharAt >= 'A') {
                    if (i4 != -1) {
                        i5 = -1;
                    } else {
                        i5 = -1;
                    }
                    if (i5 == -1) {
                        return null;
                    }
                    return new wv7(yv7.t, i6, i5 + 1);
                }
                if (i4 != -1) {
                    i5 = -1;
                } else {
                    i5 = -1;
                }
                if (i5 == -1) {
                    return null;
                }
                return new wv7(yv7.t, i6, i5 + 1);
                z3 = true;
            }
            i3++;
            z = z3;
            i4 = i4;
            i5 = i3;
        }
        if (i4 != -1) {
            i5 = -1;
        } else {
            i5 = -1;
        }
        if (i5 == -1) {
            return null;
        }
        return new wv7(yv7.t, i6, i5 + 1);
    }

    @Override // defpackage.qt1
    public final byte[] c(byte[] bArr, int i, int i2) {
        switch (this.q) {
            case 6:
                return Arrays.copyOfRange(bArr, i, i2 + i);
            case 7:
            default:
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                return bArr2;
            case 8:
                return Arrays.copyOfRange(bArr, i, i2 + i);
        }
    }

    @Override // defpackage.fr4
    public final Object d(Provider provider) {
        switch (this.q) {
            case 27:
                return provider == null ? Cipher.getInstance("SHA-512") : Cipher.getInstance("SHA-512", provider);
            case 28:
                return provider == null ? KeyAgreement.getInstance("SHA-512") : KeyAgreement.getInstance("SHA-512", provider);
            default:
                return provider == null ? KeyFactory.getInstance("SHA-512") : KeyFactory.getInstance("SHA-512", provider);
        }
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        int i2 = 0;
        switch (this.q) {
            case 0:
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i2 < length) {
                    int i5 = iArr[i2];
                    iArr2[i3] = i4;
                    i4 += i5;
                    i2++;
                    i3++;
                }
                break;
            default:
                int i6 = 0;
                for (int i7 : iArr) {
                    i6 += i7;
                }
                int length2 = iArr.length;
                int i8 = i - i6;
                int i9 = 0;
                while (i2 < length2) {
                    int i10 = iArr[i2];
                    iArr2[i9] = i8;
                    i8 += i10;
                    i2++;
                    i9++;
                }
                break;
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(jk3 jk3Var, wv0 wv0Var, la3 la3Var) {
        ki3 ki3Var;
        if (la3Var instanceof ki3) {
            ki3Var = (ki3) la3Var;
            int i = ki3Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ki3Var.y = i - Integer.MIN_VALUE;
            } else {
                ki3Var = new ki3(this, la3Var);
            }
        } else {
            ki3Var = new ki3(this, la3Var);
        }
        Object objM0 = ki3Var.w;
        int i2 = ki3Var.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objM0);
            ki3Var.v = wv0Var;
            ki3Var.y = 1;
            qk3 qk3Var = (qk3) jk3Var;
            objM0 = leg.M0(ki3Var, new p6(qk3Var, ja3Var, (byte) 16), qk3Var.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wv0Var = ki3Var.v;
            d26.N(objM0);
        }
        List<rk3> list = (List) objM0;
        HashMap map = new HashMap(list.size());
        for (rk3 rk3Var : list) {
            String str = rk3Var.b.name() + ":" + rk3Var.c + ":" + rk3Var.d;
            String str2 = rk3Var.e;
            if (str2 == null) {
                str2 = "";
            } else {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
            }
            map.put(str, str2);
        }
        return new li3(map, wv0Var);
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        return leg.l0(Boolean.TRUE);
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return "AbsoluteArrangement#Left";
            case 1:
                return "AbsoluteArrangement#Right";
            case 14:
                return "opencensus-trace-span-key";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ae0(byte b) {
        this.q = b;
    }
}
