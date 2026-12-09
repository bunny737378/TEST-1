package defpackage;

import android.content.res.Configuration;
import android.net.Uri;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c2i {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;

    public static final ksi A(Uri uri) {
        return ul8.d0(uri.toString());
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    public static final uoe B(kmj kmjVar) {
        String str;
        String str2;
        String str3;
        String strConcat;
        voj vojVar;
        String str4;
        String str5;
        Long l;
        String strValueOf;
        kmjVar.getClass();
        String str6 = kmjVar.p;
        soj sojVar = kmjVar.r;
        Long l2 = kmjVar.a;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            bpj bpjVar = kmjVar.q;
            if (bpjVar != null) {
                Boolean bool = bpjVar.b;
                Boolean bool2 = Boolean.TRUE;
                if (e77.i(bool, bool2) && !e77.i(bpjVar.a, bool2)) {
                    boolean z = (e77.i(kmjVar.k, bool2) || kmjVar.t()) ? false : true;
                    yoj yojVar = sojVar != null ? sojVar.b : null;
                    String strValueOf2 = String.valueOf(jLongValue);
                    String str7 = kmjVar.b;
                    String str8 = str7 == null ? "" : str7;
                    if (sojVar == null || (l = sojVar.a) == null || (strValueOf = String.valueOf(l.longValue())) == null) {
                        str = str6 == null ? "" : str6;
                    } else {
                        str = strValueOf;
                    }
                    if (yojVar == null || (str5 = yojVar.b) == null) {
                        if (yojVar != null) {
                            str2 = yojVar.a;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str3 = str6;
                        } else {
                            str3 = str2;
                        }
                    } else {
                        if (xcg.X0(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            str3 = str5;
                        } else {
                            if (yojVar != null) {
                                str2 = yojVar.a;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str3 = str6;
                            } else {
                                str3 = str2;
                            }
                        }
                    }
                    if (sojVar == null || (vojVar = sojVar.c) == null || (str4 = vojVar.a) == null) {
                        strConcat = null;
                    } else {
                        if (xcg.X0(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            strConcat = "https://api.wetrakr.com/uploads/avatars/".concat(str4);
                        } else {
                            strConcat = null;
                        }
                    }
                    String str9 = kmjVar.c;
                    String str10 = (str9 == null || xcg.X0(str9)) ? null : str9;
                    Integer num = kmjVar.h;
                    return new uoe(strValueOf2, str8, str, str3, strConcat, str10, (num == null && (num = kmjVar.i) == null) ? 0 : num.intValue(), z, z, null, null, kmjVar.u, 1536);
                }
            }
        }
        return null;
    }

    public static final sui C(x0g x0gVar) {
        x0gVar.getClass();
        String str = x0gVar.c;
        String str2 = x0gVar.d;
        if (str2 == null) {
            str2 = str;
        }
        return new sui(str, str2, x0gVar.e, x0gVar.b, false, x0gVar.f, null, null, null, null, false, 32720);
    }

    public static final sui D(oei oeiVar) {
        String string;
        String string2;
        oeiVar.getClass();
        String str = oeiVar.a;
        String strB = oeiVar.b();
        String strA = oeiVar.a();
        String strC = oeiVar.c();
        boolean z = oeiVar.b;
        boolean z2 = oeiVar.e || oeiVar.f;
        String str2 = oeiVar.j;
        String str3 = oeiVar.l;
        String str4 = (str3 == null || (string2 = xcg.y1(str3).toString()) == null || string2.length() <= 0) ? null : string2;
        String str5 = oeiVar.k;
        return new sui(str, strB, strA, strC, z, z2, str2, null, str4, (str5 == null || (string = xcg.y1(str5).toString()) == null || string.length() <= 0) ? null : string, false, 31872);
    }

    public static int E(byte[] bArr, int i, ie0 ie0Var) throws c2l {
        int iV = V(bArr, i, ie0Var);
        int i2 = ie0Var.a;
        if (i2 < 0) {
            vm4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iV) {
            vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        if (i2 == 0) {
            ie0Var.c = rzk.t;
            return iV;
        }
        ie0Var.c = rzk.o(bArr, iV, i2);
        return iV + i2;
    }

    public static void F(ufl uflVar, ufl uflVar2) {
        if (uflVar != null) {
            if (uflVar2 != null) {
                if (uflVar.q == uflVar2 && !O(uflVar)) {
                    Trace.endSection();
                    return;
                } else if (uflVar == uflVar2.q && !O(uflVar2)) {
                    Q(uflVar2);
                    return;
                }
            }
            M(uflVar);
        }
        if (uflVar2 != null) {
            J(uflVar2);
        }
    }

    public static /* synthetic */ boolean G(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, awk awkVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(awkVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(awkVar) != obj && atomicReferenceFieldUpdater.get(awkVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static int H(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public static dsk I(fnk fnkVar, gi giVar, ArrayList arrayList, boolean z) {
        dsk dskVarA;
        int i;
        u1l.b(1, "reduce", arrayList);
        u1l.c(2, "reduce", arrayList);
        dsk dskVarC = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
        if (!(dskVarC instanceof upk)) {
            ds.i("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            dskVarA = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
            if (dskVarA instanceof kok) {
                ds.i("Failed to parse initial value");
                return null;
            }
        } else {
            if (fnkVar.s() == 0) {
                ds.r("Empty array with no initial value error");
                return null;
            }
            dskVarA = null;
        }
        upk upkVar = (upk) dskVarC;
        int iS = fnkVar.s() - 1;
        if (z) {
            i = 0;
        } else {
            i = iS;
            iS = 0;
        }
        int i2 = true == z ? 1 : -1;
        if (dskVarA == null) {
            dskVarA = fnkVar.t(i);
            i += i2;
        }
        while ((iS - i) * i2 >= 0) {
            if (fnkVar.v(i)) {
                dskVarA = upkVar.a(giVar, Arrays.asList(dskVarA, fnkVar.t(i), new cpk(Double.valueOf(i)), fnkVar));
                if (dskVarA instanceof kok) {
                    ds.r("Reduce operation failed");
                    return null;
                }
                i += i2;
            } else {
                i += i2;
            }
        }
        return dskVarA;
    }

    public static void J(ufl uflVar) {
        if (O(uflVar) || uflVar.q == null) {
            Trace.beginSection(uflVar.u);
            Q(uflVar);
        } else {
            J(uflVar.q);
            Q(uflVar);
        }
    }

    public static int K(x3l x3lVar, byte[] bArr, int i, int i2, int i3, ie0 ie0Var) throws c2l {
        a1l a1lVarB = x3lVar.b();
        int iZ = Z(a1lVarB, x3lVar, bArr, i, i2, i3, ie0Var);
        x3lVar.a(a1lVarB);
        ie0Var.c = a1lVarB;
        return iZ;
    }

    public static fnk L(fnk fnkVar, gi giVar, csk cskVar, Boolean bool, Boolean bool2) {
        fnk fnkVar2 = new fnk();
        Iterator itR = fnkVar.r();
        while (itR.hasNext()) {
            int iIntValue = ((Integer) itR.next()).intValue();
            if (fnkVar.v(iIntValue)) {
                dsk dskVarA = cskVar.a(giVar, Arrays.asList(fnkVar.t(iIntValue), new cpk(Double.valueOf(iIntValue)), fnkVar));
                if (dskVarA.b().equals(bool)) {
                    break;
                }
                if (bool2 == null || dskVarA.b().equals(bool2)) {
                    fnkVar2.u(iIntValue, dskVarA);
                }
            }
        }
        return fnkVar2;
    }

    public static void M(ufl uflVar) {
        if (O(uflVar) || uflVar.q == null) {
            Trace.endSection();
            Trace.endSection();
        } else {
            Trace.endSection();
            M(uflVar.q);
        }
    }

    public static int N(x3l x3lVar, byte[] bArr, int i, int i2, ie0 ie0Var) throws c2l {
        a1l a1lVarB = x3lVar.b();
        int iA0 = a0(a1lVarB, x3lVar, bArr, i, i2, ie0Var);
        x3lVar.a(a1lVarB);
        ie0Var.c = a1lVarB;
        return iA0;
    }

    public static boolean O(ufl uflVar) {
        return uflVar.w != Thread.currentThread();
    }

    public static int P(x3l x3lVar, int i, byte[] bArr, int i2, int i3, l1l l1lVar, ie0 ie0Var) throws c2l {
        int iN = N(x3lVar, bArr, i2, i3, ie0Var);
        l1lVar.add(ie0Var.c);
        while (iN < i3) {
            int iV = V(bArr, iN, ie0Var);
            if (i != ie0Var.a) {
                break;
            }
            iN = N(x3lVar, bArr, iV, i3, ie0Var);
            l1lVar.add(ie0Var.c);
        }
        return iN;
    }

    public static void Q(ufl uflVar) {
        String strSubstring = uflVar.v;
        AtomicReference atomicReference = agl.a;
        if (strSubstring.length() > 127) {
            strSubstring = strSubstring.substring(0, 127);
        }
        Trace.beginSection(strSubstring);
    }

    public static boolean R(byte b2) {
        return b2 > -65;
    }

    public static int S(byte[] bArr, int i, l1l l1lVar, ie0 ie0Var) throws c2l {
        d1l d1lVar = (d1l) l1lVar;
        int iV = V(bArr, i, ie0Var);
        int i2 = ie0Var.a;
        if (i2 < 0) {
            vm4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 > bArr.length - iV) {
            vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i3 = i2 + iV;
        while (iV < i3) {
            iV = V(bArr, iV, ie0Var);
            d1lVar.l(ie0Var.a);
        }
        if (iV == i3) {
            return iV;
        }
        vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f A[PHI: r5
      0x009f: PHI (r5v7 byte) = (r5v6 byte), (r5v12 byte) binds: [B:45:0x009a, B:47:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b7 A[SYNTHETIC] */
    public static int T(byte[] bArr, int i, ie0 ie0Var) throws c2l {
        int iV = V(bArr, i, ie0Var);
        int i2 = ie0Var.a;
        if (i2 < 0) {
            vm4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        if (i2 == 0) {
            ie0Var.c = "";
            return iV;
        }
        int i3 = l5l.a;
        int length = bArr.length;
        if ((iV | i2 | ((length - iV) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iV), Integer.valueOf(i2)));
        }
        int i4 = iV + i2;
        char[] cArr = new char[i2];
        int i5 = 0;
        while (iV < i4) {
            byte b2 = bArr[iV];
            if (b2 < 0) {
                break;
            }
            iV++;
            cArr[i5] = (char) b2;
            i5++;
        }
        while (iV < i4) {
            int i6 = iV + 1;
            byte b3 = bArr[iV];
            if (b3 >= 0) {
                cArr[i5] = (char) b3;
                i5++;
                iV = i6;
                while (iV < i4) {
                    byte b4 = bArr[iV];
                    if (b4 < 0) {
                        break;
                    }
                    iV++;
                    cArr[i5] = (char) b4;
                    i5++;
                }
            } else {
                if (b3 >= -32) {
                    if (b3 >= -16) {
                        if (i6 >= i4 - 2) {
                            vm4.l("Protocol message had invalid UTF-8.");
                            return 0;
                        }
                        byte b5 = bArr[i6];
                        int i7 = iV + 3;
                        byte b6 = bArr[iV + 2];
                        iV += 4;
                        byte b7 = bArr[i7];
                        if (!R(b5)) {
                            if ((((b5 + 112) + (b3 << 28)) >> 30) == 0 && !R(b6) && !R(b7)) {
                                int i8 = ((b3 & 7) << 18) | ((b5 & 63) << 12) | ((b6 & 63) << 6) | (b7 & 63);
                                cArr[i5] = (char) ((i8 >>> 10) + 55232);
                                cArr[i5 + 1] = (char) ((i8 & 1023) + 56320);
                                i5 += 2;
                            }
                        }
                        vm4.l("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    if (i6 >= i4 - 1) {
                        vm4.l("Protocol message had invalid UTF-8.");
                        return 0;
                    }
                    int i9 = i5 + 1;
                    int i10 = iV + 2;
                    byte b8 = bArr[i6];
                    iV += 3;
                    byte b9 = bArr[i10];
                    if (!R(b8)) {
                        if (b3 != -32) {
                            if (b3 != -19) {
                                if (!R(b9)) {
                                    cArr[i5] = (char) (((b3 & 15) << 12) | ((b8 & 63) << 6) | (b9 & 63));
                                    i5 = i9;
                                }
                            } else if (b8 < -96) {
                                b3 = -19;
                                if (!R(b9)) {
                                    cArr[i5] = (char) (((b3 & 15) << 12) | ((b8 & 63) << 6) | (b9 & 63));
                                    i5 = i9;
                                }
                            }
                        } else if (b8 >= -96) {
                            b3 = -32;
                            if (b3 != -19) {
                                if (!R(b9)) {
                                    cArr[i5] = (char) (((b3 & 15) << 12) | ((b8 & 63) << 6) | (b9 & 63));
                                    i5 = i9;
                                }
                            } else if (b8 < -96) {
                                b3 = -19;
                                if (!R(b9)) {
                                    cArr[i5] = (char) (((b3 & 15) << 12) | ((b8 & 63) << 6) | (b9 & 63));
                                    i5 = i9;
                                }
                            }
                        }
                    }
                    vm4.l("Protocol message had invalid UTF-8.");
                    return 0;
                }
                if (i6 >= i4) {
                    vm4.l("Protocol message had invalid UTF-8.");
                    return 0;
                }
                int i11 = i5 + 1;
                iV += 2;
                byte b10 = bArr[i6];
                if (b3 < -62 || R(b10)) {
                    vm4.l("Protocol message had invalid UTF-8.");
                    return 0;
                }
                cArr[i5] = (char) (((b3 & 31) << 6) | (b10 & 63));
                i5 = i11;
            }
        }
        ie0Var.c = new String(cArr, 0, i5);
        return i4;
    }

    public static int U(int i, byte[] bArr, int i2, int i3, t4l t4lVar, ie0 ie0Var) throws c2l {
        if ((i >>> 3) == 0) {
            vm4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iY = Y(bArr, i2, ie0Var);
            t4lVar.c(i, Long.valueOf(ie0Var.b));
            return iY;
        }
        if (i4 == 1) {
            t4lVar.c(i, Long.valueOf(c0(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iV = V(bArr, i2, ie0Var);
            int i5 = ie0Var.a;
            if (i5 < 0) {
                vm4.l("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return 0;
            }
            if (i5 > bArr.length - iV) {
                vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if (i5 == 0) {
                t4lVar.c(i, rzk.t);
            } else {
                t4lVar.c(i, rzk.o(bArr, iV, i5));
            }
            return iV + i5;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                t4lVar.c(i, Integer.valueOf(H(i2, bArr)));
                return i2 + 4;
            }
            vm4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i6 = (i & (-8)) | 4;
        t4l t4lVarB = t4l.b();
        int i7 = ie0Var.d + 1;
        ie0Var.d = i7;
        d0(i7);
        int i8 = 0;
        while (i2 < i3) {
            int iV2 = V(bArr, i2, ie0Var);
            int i9 = ie0Var.a;
            if (i9 == i6) {
                i8 = i9;
                i2 = iV2;
                break;
            }
            i2 = U(i9, bArr, iV2, i3, t4lVarB, ie0Var);
            i8 = i9;
        }
        ie0Var.d--;
        if (i2 > i3 || i8 != i6) {
            vm4.l("Failed to parse the message.");
            return 0;
        }
        t4lVar.c(i, t4lVarB);
        return i2;
    }

    public static int V(byte[] bArr, int i, ie0 ie0Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return W(b2, i2, ie0Var, bArr);
        }
        ie0Var.a = b2;
        return i2;
    }

    public static int W(int i, int i2, ie0 ie0Var, byte[] bArr) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            ie0Var.a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            ie0Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            ie0Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            ie0Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                ie0Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int X(int i, byte[] bArr, int i2, int i3, l1l l1lVar, ie0 ie0Var) {
        d1l d1lVar = (d1l) l1lVar;
        int iV = V(bArr, i2, ie0Var);
        d1lVar.l(ie0Var.a);
        while (iV < i3) {
            int iV2 = V(bArr, iV, ie0Var);
            if (i != ie0Var.a) {
                break;
            }
            iV = V(bArr, iV2, ie0Var);
            d1lVar.l(ie0Var.a);
        }
        return iV;
    }

    public static int Y(byte[] bArr, int i, ie0 ie0Var) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            ie0Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        ie0Var.b = j2;
        return i3;
    }

    public static int Z(Object obj, x3l x3lVar, byte[] bArr, int i, int i2, int i3, ie0 ie0Var) throws c2l {
        int i4 = ie0Var.d + 1;
        ie0Var.d = i4;
        d0(i4);
        int iS = ((k3l) x3lVar).s(obj, bArr, i, i2, i3, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return iS;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    public static final void a(final tke tkeVar, final nz1 nz1Var, final long j, final d17 d17Var, final int i, final float f, uu5 uu5Var, final int i2) {
        Integer numValueOf;
        final int iIntValue;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-796102761);
        int i3 = i2 | (uu5Var2.g(tkeVar) ? 4 : 2) | (uu5Var2.e(nz1Var.ordinal()) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128) | (uu5Var2.g(d17Var) ? 2048 : 1024) | (uu5Var2.e(i) ? 16384 : 8192) | (uu5Var2.d(f) ? 131072 : 65536);
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            final long j2 = nz1Var == nz1.q ? 1297036692682702848L : 1513209470501519360L;
            Iterator<E> it = tkeVar.g.iterator();
            if (it.hasNext()) {
                uke ukeVar = (uke) it.next();
                numValueOf = Integer.valueOf(ukeVar.b + ukeVar.c);
                while (it.hasNext()) {
                    uke ukeVar2 = (uke) it.next();
                    Integer numValueOf2 = Integer.valueOf(ukeVar2.b + ukeVar2.c);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                iIntValue = 1;
            } else {
                Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
            }
            pr9 pr9Var = pr9.q;
            float f2 = 1.0f;
            sr9 sr9VarH = ttf.h(ttf.f(leg.J0(pr9Var, 0.0f, i, 0.0f, 0.0f, 13), 1.0f), 0.0f + f);
            boolean zE = ((i3 & 14) == 4) | ((458752 & i3) == 131072) | uu5Var2.e(iIntValue) | uu5Var2.f(j2) | ((i3 & 896) == 256);
            Object objT = uu5Var2.T();
            if (zE || objT == a13.a) {
                objT = new gt5() { // from class: i9j
                    @Override // defpackage.gt5
                    public final Object j(Object obj) throws Throwable {
                        ai2 ai2Var;
                        long j3;
                        long j4;
                        long j5;
                        i9j i9jVar = this;
                        long j6 = j2;
                        long j7 = j;
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        tke tkeVar2 = tkeVar;
                        int iB = ((k0) tkeVar2.g).b();
                        int i4 = 1;
                        if (iB < 1) {
                            iB = 1;
                        }
                        float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - ((iB - 1) * 24.0f)) / iB;
                        int i5 = 0;
                        for (Object obj2 : tkeVar2.g) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            uke ukeVar3 = (uke) obj2;
                            float fIntBitsToFloat2 = (fIntBitsToFloat + 24.0f) * i5;
                            if (ph4Var.getLayoutDirection() == eh7.t) {
                                fIntBitsToFloat2 = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - fIntBitsToFloat2) - fIntBitsToFloat;
                            }
                            float f3 = fIntBitsToFloat2;
                            int i7 = ukeVar3.b;
                            int i8 = ukeVar3.c;
                            int i9 = i7 + i8;
                            float f4 = f;
                            float fMax = i9 == 0 ? 9.0f : Math.max((i9 * f4) / iIntValue, 18.0f);
                            float f5 = f4 - fMax;
                            ew ewVarA = hw.a();
                            ew.d(ewVarA, new ghd(f3, f5, f3 + fIntBitsToFloat, f4, 4724276010211606528L, 4724276010211606528L, 0L, 0L));
                            ai2 ai2VarE0 = ph4Var.E0();
                            long jO = ai2VarE0.O();
                            ai2VarE0.H().j();
                            try {
                                ((p26) ai2VarE0.t).g(ewVarA, i4);
                                if (i9 == 0) {
                                    try {
                                        ph4 ph4Var2 = ph4Var;
                                        j4 = jO;
                                        try {
                                            ph4.H0(ph4Var2, j6, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), 0.0f, null, 0, 120);
                                            ph4Var = ph4Var2;
                                            ai2Var = ai2VarE0;
                                            j5 = j7;
                                            lra.v(ai2Var, j4);
                                            i4 = i4;
                                            j7 = j5;
                                            i5 = i6;
                                            i9jVar = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            ai2VarE0 = ai2VarE0;
                                            ai2Var = ai2VarE0;
                                            j3 = j4;
                                            lra.v(ai2Var, j3);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j4 = jO;
                                    }
                                } else {
                                    j4 = jO;
                                    float f6 = (i8 * fMax) / i9;
                                    try {
                                        ai2Var = ai2VarE0;
                                        try {
                                            ph4.H0(ph4Var, wl2.c(0.6f, j7), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fMax - f6)) & 4294967295L), 0.0f, null, 0, 120);
                                            j5 = j7;
                                            ph4 ph4Var3 = ph4Var;
                                            ph4.H0(ph4Var3, j5, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4 - f6)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), 0.0f, null, 0, 120);
                                            ph4Var = ph4Var3;
                                            lra.v(ai2Var, j4);
                                            i4 = i4;
                                            j7 = j5;
                                            i5 = i6;
                                            i9jVar = this;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        ai2Var = ai2VarE0;
                                    }
                                }
                                j3 = j4;
                            } catch (Throwable th5) {
                                th = th5;
                                ai2Var = ai2VarE0;
                                j3 = jO;
                            }
                            lra.v(ai2Var, j3);
                            throw th;
                        }
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT);
            }
            boolean z = false;
            bn1.a(sr9VarH, (gt5) objT, uu5Var2, 0);
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
            xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var2, 6);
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
            uu5Var2.i0(634255536);
            Iterator<E> it2 = tkeVar.g.iterator();
            while (it2.hasNext()) {
                String str = ((uke) it2.next()).a;
                xj7 xj7Var = new xj7(f2, true);
                Set set = fke.a;
                uu5 uu5Var3 = uu5Var2;
                leg.I(str, xj7Var, fke.o(new t5h(d17Var.b, 0L, null, null, cki.a, 0L, 0L, 3, 0, 0L, null, null, 0, 16744414), 36.0f, 42.0f, po5.y), null, 0, false, 1, 0, null, uu5Var3, 1572864, 952);
                f2 = f2;
                z = z;
                uu5Var2 = uu5Var3;
            }
            uu5Var2.r(z);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(nz1Var, j, d17Var, i, f, i2) { // from class: j9j
                public final /* synthetic */ nz1 t;
                public final /* synthetic */ long u;
                public final /* synthetic */ d17 v;
                public final /* synthetic */ int w;
                public final /* synthetic */ float x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    c2i.a(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static int a0(Object obj, x3l x3lVar, byte[] bArr, int i, int i2, ie0 ie0Var) throws c2l {
        int iW = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iW = W(i3, iW, ie0Var, bArr);
            i3 = ie0Var.a;
        }
        int i4 = iW;
        if (i3 < 0 || i3 > i2 - i4) {
            vm4.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        int i5 = ie0Var.d + 1;
        ie0Var.d = i5;
        d0(i5);
        int i6 = i4 + i3;
        x3lVar.e(obj, bArr, i4, i6, ie0Var);
        ie0Var.d--;
        ie0Var.c = obj;
        return i6;
    }

    public static final void b(tke tkeVar, nz1 nz1Var, long j, d17 d17Var, int i, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var3.k0(673594162);
        int i3 = i2 | (uu5Var3.g(tkeVar) ? 4 : 2) | (uu5Var3.e(nz1Var.ordinal()) ? 32 : 16) | (uu5Var3.f(j) ? 256 : 128) | (uu5Var3.g(d17Var) ? 2048 : 1024) | (uu5Var3.e(i) ? 16384 : 8192);
        if (uu5Var3.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, i, 0.0f, 0.0f, 13);
            pr9 pr9Var2 = pr9Var;
            xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var3, 6);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarJ0);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z = uu5Var3.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF0);
            uu5Var3.i0(-754500580);
            String str = tkeVar.e;
            k3b k3bVar = str != null ? new k3b(str, new wl2(wl2.c(0.6f, j))) : null;
            String str2 = tkeVar.f;
            ArrayList arrayList = (ArrayList) ze0.M0(new k3b[]{k3bVar, str2 != null ? new k3b(str2, new wl2(j)) : null});
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                k3b k3bVar2 = (k3b) arrayList.get(i4);
                String str3 = (String) k3bVar2.q;
                long j2 = ((wl2) k3bVar2.t).a;
                ArrayList arrayList2 = arrayList;
                sr9 sr9VarG0 = leg.G0(g9h.p(pr9Var2, nz1Var, khd.a(50)), 24.0f, 12.0f);
                int i6 = size;
                xhd xhdVarA2 = uhd.a(new ee0(18.0f, true, new ds()), xe8.E, uu5Var3, 54);
                int iHashCode2 = Long.hashCode(uu5Var3.U);
                scb scbVarM2 = uu5Var3.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarG0);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var4, uu5Var3, xhdVarA2);
                tl8.P(e00Var3, uu5Var3, scbVarM2);
                tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                tl8.P(e00Var, uu5Var3, sr9VarF1);
                tn1.a(0, uu5Var3, v76.w(ttf.p(pr9Var2, 21.0f), j2, khd.a));
                Set set = fke.a;
                uu5 uu5Var4 = uu5Var3;
                leg.I(str3, null, fke.o(new t5h(d17Var.a, 0L, null, null, cki.a, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 1, 0, null, uu5Var4, 1572864, 954);
                uu5Var4.r(true);
                e00Var2 = e00Var2;
                uu5Var3 = uu5Var4;
                e00Var4 = e00Var4;
                za7Var = za7Var;
                e00Var3 = e00Var3;
                i4 = i5;
                arrayList = arrayList2;
                size = i6;
                pr9Var2 = pr9Var2;
            }
            uu5Var2 = uu5Var3;
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p01(tkeVar, nz1Var, j, d17Var, i, i2);
        }
    }

    public static int b0(int i, byte[] bArr, int i2, int i3, ie0 ie0Var) throws c2l {
        if ((i >>> 3) == 0) {
            vm4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return Y(bArr, i2, ie0Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return V(bArr, i2, ie0Var) + ie0Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            vm4.l("Protocol message contained an invalid tag (zero).");
            return 0;
        }
        int i5 = (i & (-8)) | 4;
        int i6 = ie0Var.d + 1;
        ie0Var.d = i6;
        d0(i6);
        int i7 = 0;
        while (i2 < i3) {
            i2 = V(bArr, i2, ie0Var);
            i7 = ie0Var.a;
            if (i7 == i5) {
                break;
            }
            i2 = b0(i7, bArr, i2, i3, ie0Var);
        }
        ie0Var.d--;
        if (i2 <= i3 && i7 == i5) {
            return i2;
        }
        vm4.l("Failed to parse the message.");
        return 0;
    }

    public static final void c(int i, uu5 uu5Var, ArrayList arrayList) {
        uu5Var.k0(619899573);
        byte b2 = 2;
        int i2 = (uu5Var.g(arrayList) ? 4 : 2) | i;
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            boolean z = uu5Var.k(x13.j) == eh7.t;
            Integer num = 132;
            Integer num2 = 198;
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ttf.q(pr9Var, ((arrayList.size() - 1) * 36) + iIntValue + 28, iIntValue2 + 28);
            wa9 wa9VarC = tn1.c(xe8.x, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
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
            uu5Var.i0(739192567);
            Iterator it = zsk.W(bn1.E(arrayList)).iterator();
            while (true) {
                t47 t47Var = (t47) it;
                if (!t47Var.u) {
                    break;
                }
                int iNextInt = t47Var.nextInt();
                int size = (arrayList.size() - 1) - iNextInt;
                float size2 = (size - ((arrayList.size() - 1) / 2.0f)) * 7.0f;
                rt6 rt6Var = (rt6) arrayList.get(iNextInt);
                sr9 sr9VarQ2 = ttf.q(tl8.G(pr9Var, (size * 36) + 14, 0.0f, 2), iIntValue, iIntValue2);
                boolean zH = uu5Var.h(z) | uu5Var.d(size2);
                Object objT = uu5Var.T();
                if (zH || objT == a13.a) {
                    objT = new flg(z, size2, b3);
                    uu5Var.t0(objT);
                }
                ch2.g(rt6Var, ick.Z(sr9VarQ2, (gt5) objT), 18.0f, 0L, 0.0f, true, uu5Var, 221568, 8);
                pr9Var = pr9Var;
                iIntValue = iIntValue;
                iIntValue2 = iIntValue2;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lld(arrayList, i, b2);
        }
    }

    public static long c0(int i, byte[] bArr) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public static final void d(tke tkeVar, fz1 fz1Var, d17 d17Var, uu5 uu5Var, int i) {
        boolean z;
        uu5Var.k0(1008902012);
        int i2 = i | (uu5Var.g(tkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.g(d17Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Set set = fke.a;
            kn5 kn5Var = cki.a;
            xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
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
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7VarH);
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
            g9h.b(ul8.N(1133799064, new ybg((Object) tkeVar, (Object) d17Var, (Object) kn5Var, (byte) 21), uu5Var), uu5Var, 6);
            leg.I(tkeVar.d, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var, 48, 1016);
            uu5Var.r(true);
            List listQ1 = ql2.q1(bn1.E(tkeVar.h), 3);
            if (listQ1.isEmpty()) {
                z = false;
                uu5Var.i0(512457474);
            } else {
                uu5Var.i0(1956192048);
                ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
                Iterator it = listQ1.iterator();
                while (it.hasNext()) {
                    arrayList.add((rt6) ql2.N0(((Number) it.next()).intValue(), fz1Var.f));
                }
                z = false;
                c(0, uu5Var, arrayList);
            }
            uu5Var.r(z);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) tkeVar, (Object) fz1Var, (Object) d17Var, i, (byte) 22);
        }
    }

    public static void d0(int i) throws c2l {
        if (i < 100) {
            return;
        }
        vm4.l("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static final void e(String str, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i, int i2) {
        boolean z3;
        int i3;
        boolean z4;
        uu5Var.k0(-1650822323);
        int i4 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            z3 = z2;
        } else {
            z3 = z2;
            i3 = i4 | (uu5Var.h(z3) ? 256 : 128);
        }
        int i6 = i3 | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i6 & 1, (i6 & 1171) != 1170)) {
            boolean z5 = i5 != 0 ? true : z3;
            hc2 hc2Var = (hc2) uu5Var.k(p6h.g);
            boolean zBooleanValue = ((Boolean) uu5Var.k(qf2.b)).booleanValue();
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.s;
            jhd jhdVarB = khd.b(100.0f);
            s1b s1bVar = lc5.a;
            boolean z6 = z5;
            ra2.e(z, et5Var, ul8.N(-902243200, new c11((byte) 11, str, z), uu5Var), null, z6, null, jhdVarB, lc5.b(qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), uu5Var), ((pl8) uu5Var.k(zk4Var)).a.q, qf2.g(wl2.c(0.2f, ((pl8) uu5Var.k(zk4Var)).a.r), uu5Var), wl2.c(0.38f, ((pl8) uu5Var.k(zk4Var)).a.q), hc2Var.d, hc2Var.e, uu5Var, 3428), null, lc5.a(z6, z, zBooleanValue ? 0L : wl2.c(0.4f, j), zBooleanValue ? 0L : wl2.c(0.2f, j), uu5Var, 224), null, null, uu5Var, ((i6 >> 3) & 14) | 384 | ((i6 >> 6) & 112) | ((i6 << 6) & 57344), 14952);
            z4 = z6;
        } else {
            uu5Var.b0();
            z4 = z3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x82(str, z, z4, et5Var, i, i2);
        }
    }

    public static final void f(nk8 nk8Var, cpd cpdVar, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-835993002);
        int i2 = i | (uu5Var.i(nk8Var) ? 4 : 2) | (uu5Var.e(cpdVar.ordinal()) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = ual.d0(R.string.mark_previous_pill_only_this, uu5Var);
            int i3 = nk8Var.c;
            String strV = ual.V(R.plurals.mark_previous_pill_this_season, i3, new Object[]{Integer.valueOf(i3)}, uu5Var);
            int i4 = nk8Var.b;
            dq4.a(ttf.f(pr9.q, 1.0f), new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1134002897, new mi9((Object) strD0, (Object) cpdVar, gt5Var, (Object) strV, (Object) nk8Var, (Object) ual.V(R.plurals.mark_previous_pill_all_previous, i4, new Object[]{Integer.valueOf(i4)}, uu5Var), (byte) 13), uu5Var), uu5Var, 1573302, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) nk8Var, (Object) cpdVar, (Object) gt5Var, i, (byte) 18);
        }
    }

    public static nzc g(View view) {
        return new nzc(view);
    }

    public static final void h(jw6 jw6Var, String str, String str2, boolean z, boolean z2, et5 et5Var, uu5 uu5Var, int i) {
        long jC;
        ll1 ll1VarC;
        uu5Var.k0(1877027162);
        int i2 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024);
        if ((i & 196608) == 0) {
            i2 |= uu5Var.i(et5Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            sr9 sr9VarQ = ayc.q(ttf.f(pr9.q, 1.0f), false, null, null, et5Var, 15);
            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            if (z) {
                uu5Var.i0(-1957649316);
                jC = wl2.c(0.1f, akd.n(uu5Var).a);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1957567755);
                jC = wl2.c(0.5f, akd.n(uu5Var).r);
                uu5Var.r(false);
            }
            if (z) {
                uu5Var.i0(-1957450017);
                ll1VarC = h8e.c(2.0f, akd.n(uu5Var).a);
                uu5Var.r(false);
            } else if (z2) {
                uu5Var.i0(-1957324436);
                ll1VarC = h8e.c(1.0f, wl2.c(0.3f, akd.n(uu5Var).A));
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1957198452);
                uu5Var.r(false);
                ll1VarC = null;
            }
            gjg.a(sr9VarQ, z3gVar, jC, 0L, 0.0f, 0.0f, ll1VarC, ul8.N(-728900705, new vd(jw6Var, z, et5Var, z2, str, str2), uu5Var), uu5Var, 12582912, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w0e(jw6Var, str, str2, z, z2, et5Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x0204  */
    /* JADX WARN: Code duplicated, block: B:108:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0258  */
    /* JADX WARN: Code duplicated, block: B:112:0x027c  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:119:0x0300  */
    /* JADX WARN: Code duplicated, block: B:121:0x034e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0367  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:132:0x0423  */
    /* JADX WARN: Code duplicated, block: B:134:0x0431  */
    /* JADX WARN: Code duplicated, block: B:137:0x043e  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:0x0137  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    /* JADX WARN: Code duplicated, block: B:87:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0181  */
    /* JADX WARN: Code duplicated, block: B:93:0x0185  */
    /* JADX WARN: Code duplicated, block: B:95:0x0192  */
    /* JADX WARN: Code duplicated, block: B:98:0x01db  */
    public static final void i(final String str, final et5 et5Var, final vt5 vt5Var, String str2, boolean z, nk8 nk8Var, uu5 uu5Var, final int i, final int i2) {
        String str3;
        int i3;
        boolean z2;
        int i4;
        int i5;
        nk8 nk8Var2;
        int i6;
        int i7;
        int i8;
        boolean z3;
        uu5 uu5Var2;
        final String str4;
        final boolean z4;
        final nk8 nk8Var3;
        f0d f0dVarW;
        String str5;
        nk8 nk8Var4;
        Object objT;
        Object obj;
        e4a e4aVar;
        Object objT2;
        e4a e4aVar2;
        Object objT3;
        e4a e4aVar3;
        Object objT4;
        e4a e4aVar4;
        Object objT5;
        e4a e4aVar5;
        Object objT6;
        t95 t95Var;
        Object objT7;
        Object obj2;
        boolean[] zArr;
        boolean zI;
        Object objT8;
        byte b2;
        ea8 ea8VarF;
        String strH;
        e4a e4aVar6;
        Object obj3;
        final int hour;
        final int minute;
        final boolean z5;
        byte b3;
        boolean zE;
        Object objT9;
        Object objT10;
        int i9;
        Long l;
        long jA;
        Long lValueOf;
        u47 u47Var;
        er3 er3Var;
        Locale locale;
        boolean zG;
        Object objT11;
        ea6 ea6Var;
        cr3 cr3Var;
        cr3 cr3VarC;
        sr9 sr9VarJ;
        sr9 sr9Var;
        Object objT12;
        o37 o37VarE;
        pr9 pr9Var = pr9.q;
        et5Var.getClass();
        vt5Var.getClass();
        uu5Var.k0(1302853575);
        int i10 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(vt5Var) ? 256 : 128);
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                str3 = str2;
                i10 |= uu5Var.g(str3) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                if ((i & 24576) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i10 |= i4;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i7 = i10 | 196608;
                    nk8Var2 = nk8Var;
                } else {
                    nk8Var2 = nk8Var;
                    if (uu5Var.i(nk8Var2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i7 = i10 | i6;
                }
                i8 = i7;
                if ((i8 & 74899) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i8 & 1, z3)) {
                    if (i11 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i3 != 0) {
                        z2 = false;
                    }
                    if (i5 != 0) {
                        nk8Var4 = null;
                    } else {
                        nk8Var4 = nk8Var2;
                    }
                    objT = uu5Var.T();
                    obj = a13.a;
                    if (objT == obj) {
                        objT = tl8.B(c1j.a);
                        uu5Var.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    objT2 = uu5Var.T();
                    if (objT2 == obj) {
                        objT2 = tl8.B(Boolean.FALSE);
                        uu5Var.t0(objT2);
                    }
                    e4aVar2 = (e4a) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = tl8.B(Boolean.FALSE);
                        uu5Var.t0(objT3);
                    }
                    e4aVar3 = (e4a) objT3;
                    objT4 = uu5Var.T();
                    if (objT4 == obj) {
                        objT4 = tl8.B(null);
                        uu5Var.t0(objT4);
                    }
                    e4aVar4 = (e4a) objT4;
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = tl8.B(null);
                        uu5Var.t0(objT5);
                    }
                    e4aVar5 = (e4a) objT5;
                    objT6 = uu5Var.T();
                    if (objT6 == obj) {
                        objT6 = tl8.B(cpd.q);
                        uu5Var.t0(objT6);
                    }
                    e4a e4aVar7 = (e4a) objT6;
                    bch bchVar = (bch) uu5Var.k(lch.a);
                    t95Var = (t95) uu5Var.k(w95.a);
                    objT7 = uu5Var.T();
                    obj2 = objT7;
                    if (objT7 == obj) {
                        boolean[] zArr2 = {false};
                        uu5Var.t0(zArr2);
                        obj2 = zArr2;
                    }
                    zArr = (boolean[]) obj2;
                    woi woiVar = woi.a;
                    zI = uu5Var.i(zArr) | uu5Var.i(t95Var);
                    objT8 = uu5Var.T();
                    b2 = 9;
                    if (zI || objT8 == obj) {
                        objT8 = new b5h(zArr, t95Var, b2);
                        uu5Var.t0(objT8);
                    }
                    jn4.c(woiVar, (gt5) objT8, uu5Var);
                    if (str != null) {
                        gu3 gu3Var = gu3.a;
                        o37VarE = gu3.E(str);
                        if (o37VarE != null) {
                            ea8VarF = rn3.b0(o37VarE, gu3.J()).a();
                        } else {
                            ea8VarF = gu3.F(str);
                        }
                    } else {
                        ea8VarF = null;
                    }
                    if (ea8VarF != null) {
                        gu3 gu3Var2 = gu3.a;
                        strH = gu3.h(ea8VarF, gu3.v());
                    } else {
                        strH = null;
                    }
                    zrc zrcVar = new zrc(str5, nk8Var4, zArr, vt5Var, ea8VarF, strH, z2, str, bchVar, e4aVar, e4aVar5, e4aVar2, e4aVar7);
                    nk8 nk8Var5 = nk8Var4;
                    boolean z6 = z2;
                    String str6 = str5;
                    qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-212157106, zrcVar, uu5Var), uu5Var, ((i8 >> 3) & 14) | 12582912, 126);
                    uu5Var2 = uu5Var;
                    if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                        uu5Var2.i0(-300779608);
                        if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        l = (Long) e4aVar4.getValue();
                        if (l != null) {
                            jA = l.longValue();
                        } else {
                            gu3 gu3Var3 = gu3.a;
                            jA = gu3.A();
                        }
                        lValueOf = Long.valueOf(jA);
                        s1b s1bVar = us3.a;
                        u47Var = gr3.b;
                        er3Var = gr3.c;
                        locale = ((kd8) uu5Var2.k(x13.l)).a;
                        Object[] objArr = new Object[0];
                        pq6 pq6VarH = rn3.H(new qj3((byte) 1), new zh1(er3Var, locale, (byte) 12));
                        zG = uu5Var2.g(lValueOf) | uu5Var2.g(lValueOf) | uu5Var2.i(u47Var) | uu5Var2.e(i9) | uu5Var2.g(er3Var) | uu5Var2.g(locale);
                        objT11 = uu5Var2.T();
                        obj3 = obj;
                        if (zG || objT11 == obj3) {
                            es3 es3Var = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                            uu5Var2.t0(es3Var);
                            objT11 = es3Var;
                        }
                        vs3 vs3Var = (vs3) bf3.Y(objArr, pq6VarH, (et5) objT11, uu5Var2, 0);
                        vs3Var.d.setValue(er3Var);
                        ea6Var = (ea6) uu5Var2.k(n86.f);
                        byte b4 = 6;
                        if (ea6Var != null) {
                            uu5Var2.i0(-299892698);
                            gr3 gr3Var = gr3.a;
                            cr3 cr3VarC2 = gr3.c(0L, uu5Var2);
                            uu5Var2.r(false);
                            uu5Var2.i0(-299479127);
                            cr3VarC = gr3.c(((pl8) uu5Var2.k(sl8.a)).a.G, uu5Var2);
                            uu5Var2.r(false);
                            uu5Var2.i0(-299207722);
                            jhd jhdVar = n86.g;
                            sr9VarJ = n86.j(dtk.g(pr9Var, jhdVar), ea6Var, jhdVar, uu5Var2, 0, 0);
                            uu5Var2.r(false);
                            cr3Var = cr3VarC2;
                        } else {
                            uu5Var2.i0(-299803480);
                            gr3 gr3Var2 = gr3.a;
                            cr3 cr3VarD = gr3.d(((pl8) uu5Var2.k(sl8.a)).a, uu5Var2, (6 << 3) & 112);
                            uu5Var2.r(false);
                            uu5Var2.i0(-299362505);
                            uu5Var2.r(false);
                            uu5Var2.i0(-299207723);
                            uu5Var2.r(false);
                            cr3Var = cr3VarD;
                            cr3VarC = cr3Var;
                            sr9VarJ = null;
                        }
                        if (sr9VarJ == null) {
                            sr9Var = pr9Var;
                        } else {
                            sr9Var = sr9VarJ;
                        }
                        objT12 = uu5Var2.T();
                        if (objT12 == obj3) {
                            objT12 = new t7g(e4aVar2, (byte) 18);
                            uu5Var2.t0(objT12);
                        }
                        cz2 cz2VarN = ul8.N(544647610, new cri(vs3Var, e4aVar4, e4aVar2, e4aVar3, (byte) 3), uu5Var2);
                        cz2 cz2VarN2 = ul8.N(-309891848, new iu(e4aVar2, b4), uu5Var2);
                        cz2 cz2VarN3 = ul8.N(-1363263613, new ixe((Object) vs3Var, (Object) cr3VarC, (byte) 9), uu5Var2);
                        e4aVar6 = e4aVar3;
                        kr3.a((et5) objT12, cz2VarN, sr9Var, cz2VarN2, null, cr3Var, null, cz2VarN3, uu5Var2, 100666422);
                        uu5Var2.r(false);
                    } else {
                        e4aVar6 = e4aVar3;
                        obj3 = obj;
                        uu5Var2.i0(-298239685);
                        uu5Var2.r(false);
                    }
                    if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                        uu5Var2.i0(-298154094);
                        gu3 gu3Var4 = gu3.a;
                        o37 o37VarE2 = q37.a.e();
                        of5 of5Var = vah.b;
                        oa8 oa8VarB0 = rn3.b0(o37VarE2, bf3.o());
                        hour = oa8VarB0.q.getHour();
                        minute = oa8VarB0.q.getMinute();
                        z5 = gu3.c;
                        z2a z2aVar = oah.a;
                        Object[] objArr2 = new Object[0];
                        b3 = 19;
                        pq6 pq6Var = new pq6(new r8g(b3), new j4h((byte) 17), (byte) 29);
                        zE = uu5Var2.e(hour) | uu5Var2.e(minute) | uu5Var2.h(z5);
                        objT9 = uu5Var2.T();
                        if (zE || objT9 == obj3) {
                            objT9 = new et5() { // from class: iah
                                @Override // defpackage.et5
                                public final Object b() {
                                    return new rah(hour, minute, 0, z5);
                                }
                            };
                            uu5Var2.t0(objT9);
                        }
                        rah rahVar = (rah) bf3.Y(objArr2, pq6Var, (et5) objT9, uu5Var2, 0);
                        objT10 = uu5Var2.T();
                        if (objT10 == obj3) {
                            objT10 = new t7g(e4aVar6, b3);
                            uu5Var2.t0(objT10);
                        }
                        cs4.t((et5) objT10, ul8.N(120917247, new czb((Object) rahVar, (Object) e4aVar4, (Object) e4aVar5, (Object) e4aVar, (Object) e4aVar6, (byte) 21), uu5Var2), null, ul8.N(-752748355, new iu(e4aVar6, (byte) 7), uu5Var2), lyb.S, ul8.N(84236890, new f7e(rahVar, (byte) 14), uu5Var2), null, null, uu5Var2, 1772598, 404);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-296300325);
                        uu5Var2.r(false);
                    }
                    str4 = str6;
                    z4 = z6;
                    nk8Var3 = nk8Var5;
                } else {
                    uu5Var2 = uu5Var;
                    uu5Var2.b0();
                    str4 = str3;
                    z4 = z2;
                    nk8Var3 = nk8Var2;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: g1j
                        @Override // defpackage.ut5
                        public final Object p(Object obj4, Object obj5) {
                            ((Integer) obj5).getClass();
                            c2i.i(str, et5Var, vt5Var, str4, z4, nk8Var3, (uu5) obj4, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i10 |= 24576;
            z2 = z;
            i5 = i2 & 32;
            if (i5 != 0) {
                i7 = i10 | 196608;
                nk8Var2 = nk8Var;
            } else {
                nk8Var2 = nk8Var;
                if (uu5Var.i(nk8Var2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i7 = i10 | i6;
            }
            i8 = i7;
            if ((i8 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i8 & 1, z3)) {
                if (i11 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i3 != 0) {
                    z2 = false;
                }
                if (i5 != 0) {
                    nk8Var4 = null;
                } else {
                    nk8Var4 = nk8Var2;
                }
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tl8.B(c1j.a);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                e4aVar2 = (e4a) objT2;
                objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT3);
                }
                e4aVar3 = (e4a) objT3;
                objT4 = uu5Var.T();
                if (objT4 == obj) {
                    objT4 = tl8.B(null);
                    uu5Var.t0(objT4);
                }
                e4aVar4 = (e4a) objT4;
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = tl8.B(null);
                    uu5Var.t0(objT5);
                }
                e4aVar5 = (e4a) objT5;
                objT6 = uu5Var.T();
                if (objT6 == obj) {
                    objT6 = tl8.B(cpd.q);
                    uu5Var.t0(objT6);
                }
                e4a e4aVar8 = (e4a) objT6;
                bch bchVar2 = (bch) uu5Var.k(lch.a);
                t95Var = (t95) uu5Var.k(w95.a);
                objT7 = uu5Var.T();
                obj2 = objT7;
                if (objT7 == obj) {
                    boolean[] zArr3 = {false};
                    uu5Var.t0(zArr3);
                    obj2 = zArr3;
                }
                zArr = (boolean[]) obj2;
                woi woiVar2 = woi.a;
                zI = uu5Var.i(zArr) | uu5Var.i(t95Var);
                objT8 = uu5Var.T();
                b2 = 9;
                if (zI) {
                    objT8 = new b5h(zArr, t95Var, b2);
                    uu5Var.t0(objT8);
                } else {
                    objT8 = new b5h(zArr, t95Var, b2);
                    uu5Var.t0(objT8);
                }
                jn4.c(woiVar2, (gt5) objT8, uu5Var);
                if (str != null) {
                    gu3 gu3Var5 = gu3.a;
                    o37VarE = gu3.E(str);
                    if (o37VarE != null) {
                        ea8VarF = rn3.b0(o37VarE, gu3.J()).a();
                    } else {
                        ea8VarF = gu3.F(str);
                    }
                } else {
                    ea8VarF = null;
                }
                if (ea8VarF != null) {
                    gu3 gu3Var6 = gu3.a;
                    strH = gu3.h(ea8VarF, gu3.v());
                } else {
                    strH = null;
                }
                zrc zrcVar2 = new zrc(str5, nk8Var4, zArr, vt5Var, ea8VarF, strH, z2, str, bchVar2, e4aVar, e4aVar5, e4aVar2, e4aVar8);
                nk8 nk8Var6 = nk8Var4;
                boolean z7 = z2;
                String str7 = str5;
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-212157106, zrcVar2, uu5Var), uu5Var, ((i8 >> 3) & 14) | 12582912, 126);
                uu5Var2 = uu5Var;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-300779608);
                    if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    l = (Long) e4aVar4.getValue();
                    if (l != null) {
                        jA = l.longValue();
                    } else {
                        gu3 gu3Var7 = gu3.a;
                        jA = gu3.A();
                    }
                    lValueOf = Long.valueOf(jA);
                    s1b s1bVar2 = us3.a;
                    u47Var = gr3.b;
                    er3Var = gr3.c;
                    locale = ((kd8) uu5Var2.k(x13.l)).a;
                    Object[] objArr3 = new Object[0];
                    pq6 pq6VarH2 = rn3.H(new qj3((byte) 1), new zh1(er3Var, locale, (byte) 12));
                    zG = uu5Var2.g(lValueOf) | uu5Var2.g(lValueOf) | uu5Var2.i(u47Var) | uu5Var2.e(i9) | uu5Var2.g(er3Var) | uu5Var2.g(locale);
                    objT11 = uu5Var2.T();
                    obj3 = obj;
                    if (zG) {
                        es3 es3Var2 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                        uu5Var2.t0(es3Var2);
                        objT11 = es3Var2;
                    } else {
                        es3 es3Var3 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                        uu5Var2.t0(es3Var3);
                        objT11 = es3Var3;
                    }
                    vs3 vs3Var2 = (vs3) bf3.Y(objArr3, pq6VarH2, (et5) objT11, uu5Var2, 0);
                    vs3Var2.d.setValue(er3Var);
                    ea6Var = (ea6) uu5Var2.k(n86.f);
                    byte b5 = 6;
                    if (ea6Var != null) {
                        uu5Var2.i0(-299892698);
                        gr3 gr3Var3 = gr3.a;
                        cr3 cr3VarC3 = gr3.c(0L, uu5Var2);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299479127);
                        cr3VarC = gr3.c(((pl8) uu5Var2.k(sl8.a)).a.G, uu5Var2);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299207722);
                        jhd jhdVar2 = n86.g;
                        sr9VarJ = n86.j(dtk.g(pr9Var, jhdVar2), ea6Var, jhdVar2, uu5Var2, 0, 0);
                        uu5Var2.r(false);
                        cr3Var = cr3VarC3;
                    } else {
                        uu5Var2.i0(-299803480);
                        gr3 gr3Var4 = gr3.a;
                        cr3 cr3VarD2 = gr3.d(((pl8) uu5Var2.k(sl8.a)).a, uu5Var2, (6 << 3) & 112);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299362505);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299207723);
                        uu5Var2.r(false);
                        cr3Var = cr3VarD2;
                        cr3VarC = cr3Var;
                        sr9VarJ = null;
                    }
                    if (sr9VarJ == null) {
                        sr9Var = pr9Var;
                    } else {
                        sr9Var = sr9VarJ;
                    }
                    objT12 = uu5Var2.T();
                    if (objT12 == obj3) {
                        objT12 = new t7g(e4aVar2, (byte) 18);
                        uu5Var2.t0(objT12);
                    }
                    cz2 cz2VarN4 = ul8.N(544647610, new cri(vs3Var2, e4aVar4, e4aVar2, e4aVar3, (byte) 3), uu5Var2);
                    cz2 cz2VarN5 = ul8.N(-309891848, new iu(e4aVar2, b5), uu5Var2);
                    cz2 cz2VarN6 = ul8.N(-1363263613, new ixe((Object) vs3Var2, (Object) cr3VarC, (byte) 9), uu5Var2);
                    e4aVar6 = e4aVar3;
                    kr3.a((et5) objT12, cz2VarN4, sr9Var, cz2VarN5, null, cr3Var, null, cz2VarN6, uu5Var2, 100666422);
                    uu5Var2.r(false);
                } else {
                    e4aVar6 = e4aVar3;
                    obj3 = obj;
                    uu5Var2.i0(-298239685);
                    uu5Var2.r(false);
                }
                if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                    uu5Var2.i0(-298154094);
                    gu3 gu3Var8 = gu3.a;
                    o37 o37VarE3 = q37.a.e();
                    of5 of5Var2 = vah.b;
                    oa8 oa8VarB1 = rn3.b0(o37VarE3, bf3.o());
                    hour = oa8VarB1.q.getHour();
                    minute = oa8VarB1.q.getMinute();
                    z5 = gu3.c;
                    z2a z2aVar2 = oah.a;
                    Object[] objArr4 = new Object[0];
                    b3 = 19;
                    pq6 pq6Var2 = new pq6(new r8g(b3), new j4h((byte) 17), (byte) 29);
                    zE = uu5Var2.e(hour) | uu5Var2.e(minute) | uu5Var2.h(z5);
                    objT9 = uu5Var2.T();
                    if (zE) {
                        objT9 = new et5() { // from class: iah
                            @Override // defpackage.et5
                            public final Object b() {
                                return new rah(hour, minute, 0, z5);
                            }
                        };
                        uu5Var2.t0(objT9);
                    } else {
                        objT9 = new et5() { // from class: iah
                            @Override // defpackage.et5
                            public final Object b() {
                                return new rah(hour, minute, 0, z5);
                            }
                        };
                        uu5Var2.t0(objT9);
                    }
                    rah rahVar2 = (rah) bf3.Y(objArr4, pq6Var2, (et5) objT9, uu5Var2, 0);
                    objT10 = uu5Var2.T();
                    if (objT10 == obj3) {
                        objT10 = new t7g(e4aVar6, b3);
                        uu5Var2.t0(objT10);
                    }
                    cs4.t((et5) objT10, ul8.N(120917247, new czb((Object) rahVar2, (Object) e4aVar4, (Object) e4aVar5, (Object) e4aVar, (Object) e4aVar6, (byte) 21), uu5Var2), null, ul8.N(-752748355, new iu(e4aVar6, (byte) 7), uu5Var2), lyb.S, ul8.N(84236890, new f7e(rahVar2, (byte) 14), uu5Var2), null, null, uu5Var2, 1772598, 404);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-296300325);
                    uu5Var2.r(false);
                }
                str4 = str7;
                z4 = z7;
                nk8Var3 = nk8Var6;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                str4 = str3;
                z4 = z2;
                nk8Var3 = nk8Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: g1j
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        c2i.i(str, et5Var, vt5Var, str4, z4, nk8Var3, (uu5) obj4, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i10 |= 3072;
        str3 = str2;
        i3 = i2 & 16;
        if (i3 != 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i10 |= i4;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                i7 = i10 | 196608;
                nk8Var2 = nk8Var;
            } else {
                nk8Var2 = nk8Var;
                if (uu5Var.i(nk8Var2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i7 = i10 | i6;
            }
            i8 = i7;
            if ((i8 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i8 & 1, z3)) {
                if (i11 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i3 != 0) {
                    z2 = false;
                }
                if (i5 != 0) {
                    nk8Var4 = null;
                } else {
                    nk8Var4 = nk8Var2;
                }
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tl8.B(c1j.a);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT2);
                }
                e4aVar2 = (e4a) objT2;
                objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT3);
                }
                e4aVar3 = (e4a) objT3;
                objT4 = uu5Var.T();
                if (objT4 == obj) {
                    objT4 = tl8.B(null);
                    uu5Var.t0(objT4);
                }
                e4aVar4 = (e4a) objT4;
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = tl8.B(null);
                    uu5Var.t0(objT5);
                }
                e4aVar5 = (e4a) objT5;
                objT6 = uu5Var.T();
                if (objT6 == obj) {
                    objT6 = tl8.B(cpd.q);
                    uu5Var.t0(objT6);
                }
                e4a e4aVar9 = (e4a) objT6;
                bch bchVar3 = (bch) uu5Var.k(lch.a);
                t95Var = (t95) uu5Var.k(w95.a);
                objT7 = uu5Var.T();
                obj2 = objT7;
                if (objT7 == obj) {
                    boolean[] zArr4 = {false};
                    uu5Var.t0(zArr4);
                    obj2 = zArr4;
                }
                zArr = (boolean[]) obj2;
                woi woiVar3 = woi.a;
                zI = uu5Var.i(zArr) | uu5Var.i(t95Var);
                objT8 = uu5Var.T();
                b2 = 9;
                if (zI) {
                    objT8 = new b5h(zArr, t95Var, b2);
                    uu5Var.t0(objT8);
                } else {
                    objT8 = new b5h(zArr, t95Var, b2);
                    uu5Var.t0(objT8);
                }
                jn4.c(woiVar3, (gt5) objT8, uu5Var);
                if (str != null) {
                    gu3 gu3Var9 = gu3.a;
                    o37VarE = gu3.E(str);
                    if (o37VarE != null) {
                        ea8VarF = rn3.b0(o37VarE, gu3.J()).a();
                    } else {
                        ea8VarF = gu3.F(str);
                    }
                } else {
                    ea8VarF = null;
                }
                if (ea8VarF != null) {
                    gu3 gu3Var10 = gu3.a;
                    strH = gu3.h(ea8VarF, gu3.v());
                } else {
                    strH = null;
                }
                zrc zrcVar3 = new zrc(str5, nk8Var4, zArr, vt5Var, ea8VarF, strH, z2, str, bchVar3, e4aVar, e4aVar5, e4aVar2, e4aVar9);
                nk8 nk8Var7 = nk8Var4;
                boolean z8 = z2;
                String str8 = str5;
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-212157106, zrcVar3, uu5Var), uu5Var, ((i8 >> 3) & 14) | 12582912, 126);
                uu5Var2 = uu5Var;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    uu5Var2.i0(-300779608);
                    if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                        i9 = 1;
                    } else {
                        i9 = 0;
                    }
                    l = (Long) e4aVar4.getValue();
                    if (l != null) {
                        jA = l.longValue();
                    } else {
                        gu3 gu3Var11 = gu3.a;
                        jA = gu3.A();
                    }
                    lValueOf = Long.valueOf(jA);
                    s1b s1bVar3 = us3.a;
                    u47Var = gr3.b;
                    er3Var = gr3.c;
                    locale = ((kd8) uu5Var2.k(x13.l)).a;
                    Object[] objArr5 = new Object[0];
                    pq6 pq6VarH3 = rn3.H(new qj3((byte) 1), new zh1(er3Var, locale, (byte) 12));
                    zG = uu5Var2.g(lValueOf) | uu5Var2.g(lValueOf) | uu5Var2.i(u47Var) | uu5Var2.e(i9) | uu5Var2.g(er3Var) | uu5Var2.g(locale);
                    objT11 = uu5Var2.T();
                    obj3 = obj;
                    if (zG) {
                        es3 es3Var4 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                        uu5Var2.t0(es3Var4);
                        objT11 = es3Var4;
                    } else {
                        es3 es3Var5 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                        uu5Var2.t0(es3Var5);
                        objT11 = es3Var5;
                    }
                    vs3 vs3Var3 = (vs3) bf3.Y(objArr5, pq6VarH3, (et5) objT11, uu5Var2, 0);
                    vs3Var3.d.setValue(er3Var);
                    ea6Var = (ea6) uu5Var2.k(n86.f);
                    byte b6 = 6;
                    if (ea6Var != null) {
                        uu5Var2.i0(-299892698);
                        gr3 gr3Var5 = gr3.a;
                        cr3 cr3VarC4 = gr3.c(0L, uu5Var2);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299479127);
                        cr3VarC = gr3.c(((pl8) uu5Var2.k(sl8.a)).a.G, uu5Var2);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299207722);
                        jhd jhdVar3 = n86.g;
                        sr9VarJ = n86.j(dtk.g(pr9Var, jhdVar3), ea6Var, jhdVar3, uu5Var2, 0, 0);
                        uu5Var2.r(false);
                        cr3Var = cr3VarC4;
                    } else {
                        uu5Var2.i0(-299803480);
                        gr3 gr3Var6 = gr3.a;
                        cr3 cr3VarD3 = gr3.d(((pl8) uu5Var2.k(sl8.a)).a, uu5Var2, (6 << 3) & 112);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299362505);
                        uu5Var2.r(false);
                        uu5Var2.i0(-299207723);
                        uu5Var2.r(false);
                        cr3Var = cr3VarD3;
                        cr3VarC = cr3Var;
                        sr9VarJ = null;
                    }
                    if (sr9VarJ == null) {
                        sr9Var = pr9Var;
                    } else {
                        sr9Var = sr9VarJ;
                    }
                    objT12 = uu5Var2.T();
                    if (objT12 == obj3) {
                        objT12 = new t7g(e4aVar2, (byte) 18);
                        uu5Var2.t0(objT12);
                    }
                    cz2 cz2VarN7 = ul8.N(544647610, new cri(vs3Var3, e4aVar4, e4aVar2, e4aVar3, (byte) 3), uu5Var2);
                    cz2 cz2VarN8 = ul8.N(-309891848, new iu(e4aVar2, b6), uu5Var2);
                    cz2 cz2VarN9 = ul8.N(-1363263613, new ixe((Object) vs3Var3, (Object) cr3VarC, (byte) 9), uu5Var2);
                    e4aVar6 = e4aVar3;
                    kr3.a((et5) objT12, cz2VarN7, sr9Var, cz2VarN8, null, cr3Var, null, cz2VarN9, uu5Var2, 100666422);
                    uu5Var2.r(false);
                } else {
                    e4aVar6 = e4aVar3;
                    obj3 = obj;
                    uu5Var2.i0(-298239685);
                    uu5Var2.r(false);
                }
                if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                    uu5Var2.i0(-298154094);
                    gu3 gu3Var12 = gu3.a;
                    o37 o37VarE4 = q37.a.e();
                    of5 of5Var3 = vah.b;
                    oa8 oa8VarB2 = rn3.b0(o37VarE4, bf3.o());
                    hour = oa8VarB2.q.getHour();
                    minute = oa8VarB2.q.getMinute();
                    z5 = gu3.c;
                    z2a z2aVar3 = oah.a;
                    Object[] objArr6 = new Object[0];
                    b3 = 19;
                    pq6 pq6Var3 = new pq6(new r8g(b3), new j4h((byte) 17), (byte) 29);
                    zE = uu5Var2.e(hour) | uu5Var2.e(minute) | uu5Var2.h(z5);
                    objT9 = uu5Var2.T();
                    if (zE) {
                        objT9 = new et5() { // from class: iah
                            @Override // defpackage.et5
                            public final Object b() {
                                return new rah(hour, minute, 0, z5);
                            }
                        };
                        uu5Var2.t0(objT9);
                    } else {
                        objT9 = new et5() { // from class: iah
                            @Override // defpackage.et5
                            public final Object b() {
                                return new rah(hour, minute, 0, z5);
                            }
                        };
                        uu5Var2.t0(objT9);
                    }
                    rah rahVar3 = (rah) bf3.Y(objArr6, pq6Var3, (et5) objT9, uu5Var2, 0);
                    objT10 = uu5Var2.T();
                    if (objT10 == obj3) {
                        objT10 = new t7g(e4aVar6, b3);
                        uu5Var2.t0(objT10);
                    }
                    cs4.t((et5) objT10, ul8.N(120917247, new czb((Object) rahVar3, (Object) e4aVar4, (Object) e4aVar5, (Object) e4aVar, (Object) e4aVar6, (byte) 21), uu5Var2), null, ul8.N(-752748355, new iu(e4aVar6, (byte) 7), uu5Var2), lyb.S, ul8.N(84236890, new f7e(rahVar3, (byte) 14), uu5Var2), null, null, uu5Var2, 1772598, 404);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-296300325);
                    uu5Var2.r(false);
                }
                str4 = str8;
                z4 = z8;
                nk8Var3 = nk8Var7;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                str4 = str3;
                z4 = z2;
                nk8Var3 = nk8Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: g1j
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        c2i.i(str, et5Var, vt5Var, str4, z4, nk8Var3, (uu5) obj4, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i10 |= 24576;
        z2 = z;
        i5 = i2 & 32;
        if (i5 != 0) {
            i7 = i10 | 196608;
            nk8Var2 = nk8Var;
        } else {
            nk8Var2 = nk8Var;
            if (uu5Var.i(nk8Var2)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i7 = i10 | i6;
        }
        i8 = i7;
        if ((i8 & 74899) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i8 & 1, z3)) {
            if (i11 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i3 != 0) {
                z2 = false;
            }
            if (i5 != 0) {
                nk8Var4 = null;
            } else {
                nk8Var4 = nk8Var2;
            }
            objT = uu5Var.T();
            obj = a13.a;
            if (objT == obj) {
                objT = tl8.B(c1j.a);
                uu5Var.t0(objT);
            }
            e4aVar = (e4a) objT;
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4aVar2 = (e4a) objT2;
            objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT3);
            }
            e4aVar3 = (e4a) objT3;
            objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = tl8.B(null);
                uu5Var.t0(objT4);
            }
            e4aVar4 = (e4a) objT4;
            objT5 = uu5Var.T();
            if (objT5 == obj) {
                objT5 = tl8.B(null);
                uu5Var.t0(objT5);
            }
            e4aVar5 = (e4a) objT5;
            objT6 = uu5Var.T();
            if (objT6 == obj) {
                objT6 = tl8.B(cpd.q);
                uu5Var.t0(objT6);
            }
            e4a e4aVar10 = (e4a) objT6;
            bch bchVar4 = (bch) uu5Var.k(lch.a);
            t95Var = (t95) uu5Var.k(w95.a);
            objT7 = uu5Var.T();
            obj2 = objT7;
            if (objT7 == obj) {
                boolean[] zArr5 = {false};
                uu5Var.t0(zArr5);
                obj2 = zArr5;
            }
            zArr = (boolean[]) obj2;
            woi woiVar4 = woi.a;
            zI = uu5Var.i(zArr) | uu5Var.i(t95Var);
            objT8 = uu5Var.T();
            b2 = 9;
            if (zI) {
                objT8 = new b5h(zArr, t95Var, b2);
                uu5Var.t0(objT8);
            } else {
                objT8 = new b5h(zArr, t95Var, b2);
                uu5Var.t0(objT8);
            }
            jn4.c(woiVar4, (gt5) objT8, uu5Var);
            if (str != null) {
                gu3 gu3Var13 = gu3.a;
                o37VarE = gu3.E(str);
                if (o37VarE != null) {
                    ea8VarF = rn3.b0(o37VarE, gu3.J()).a();
                } else {
                    ea8VarF = gu3.F(str);
                }
            } else {
                ea8VarF = null;
            }
            if (ea8VarF != null) {
                gu3 gu3Var14 = gu3.a;
                strH = gu3.h(ea8VarF, gu3.v());
            } else {
                strH = null;
            }
            zrc zrcVar4 = new zrc(str5, nk8Var4, zArr, vt5Var, ea8VarF, strH, z2, str, bchVar4, e4aVar, e4aVar5, e4aVar2, e4aVar10);
            nk8 nk8Var8 = nk8Var4;
            boolean z9 = z2;
            String str9 = str5;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-212157106, zrcVar4, uu5Var), uu5Var, ((i8 >> 3) & 14) | 12582912, 126);
            uu5Var2 = uu5Var;
            if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                uu5Var2.i0(-300779608);
                if (cf4.b(((Configuration) uu5Var2.k(st.a)).screenHeightDp, 500.0f) < 0) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                l = (Long) e4aVar4.getValue();
                if (l != null) {
                    jA = l.longValue();
                } else {
                    gu3 gu3Var15 = gu3.a;
                    jA = gu3.A();
                }
                lValueOf = Long.valueOf(jA);
                s1b s1bVar4 = us3.a;
                u47Var = gr3.b;
                er3Var = gr3.c;
                locale = ((kd8) uu5Var2.k(x13.l)).a;
                Object[] objArr7 = new Object[0];
                pq6 pq6VarH4 = rn3.H(new qj3((byte) 1), new zh1(er3Var, locale, (byte) 12));
                zG = uu5Var2.g(lValueOf) | uu5Var2.g(lValueOf) | uu5Var2.i(u47Var) | uu5Var2.e(i9) | uu5Var2.g(er3Var) | uu5Var2.g(locale);
                objT11 = uu5Var2.T();
                obj3 = obj;
                if (zG) {
                    es3 es3Var6 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                    uu5Var2.t0(es3Var6);
                    objT11 = es3Var6;
                } else {
                    es3 es3Var7 = new es3(lValueOf, lValueOf, u47Var, i9, er3Var, locale);
                    uu5Var2.t0(es3Var7);
                    objT11 = es3Var7;
                }
                vs3 vs3Var4 = (vs3) bf3.Y(objArr7, pq6VarH4, (et5) objT11, uu5Var2, 0);
                vs3Var4.d.setValue(er3Var);
                ea6Var = (ea6) uu5Var2.k(n86.f);
                byte b7 = 6;
                if (ea6Var != null) {
                    uu5Var2.i0(-299892698);
                    gr3 gr3Var7 = gr3.a;
                    cr3 cr3VarC5 = gr3.c(0L, uu5Var2);
                    uu5Var2.r(false);
                    uu5Var2.i0(-299479127);
                    cr3VarC = gr3.c(((pl8) uu5Var2.k(sl8.a)).a.G, uu5Var2);
                    uu5Var2.r(false);
                    uu5Var2.i0(-299207722);
                    jhd jhdVar4 = n86.g;
                    sr9VarJ = n86.j(dtk.g(pr9Var, jhdVar4), ea6Var, jhdVar4, uu5Var2, 0, 0);
                    uu5Var2.r(false);
                    cr3Var = cr3VarC5;
                } else {
                    uu5Var2.i0(-299803480);
                    gr3 gr3Var8 = gr3.a;
                    cr3 cr3VarD4 = gr3.d(((pl8) uu5Var2.k(sl8.a)).a, uu5Var2, (6 << 3) & 112);
                    uu5Var2.r(false);
                    uu5Var2.i0(-299362505);
                    uu5Var2.r(false);
                    uu5Var2.i0(-299207723);
                    uu5Var2.r(false);
                    cr3Var = cr3VarD4;
                    cr3VarC = cr3Var;
                    sr9VarJ = null;
                }
                if (sr9VarJ == null) {
                    sr9Var = pr9Var;
                } else {
                    sr9Var = sr9VarJ;
                }
                objT12 = uu5Var2.T();
                if (objT12 == obj3) {
                    objT12 = new t7g(e4aVar2, (byte) 18);
                    uu5Var2.t0(objT12);
                }
                cz2 cz2VarN10 = ul8.N(544647610, new cri(vs3Var4, e4aVar4, e4aVar2, e4aVar3, (byte) 3), uu5Var2);
                cz2 cz2VarN11 = ul8.N(-309891848, new iu(e4aVar2, b7), uu5Var2);
                cz2 cz2VarN12 = ul8.N(-1363263613, new ixe((Object) vs3Var4, (Object) cr3VarC, (byte) 9), uu5Var2);
                e4aVar6 = e4aVar3;
                kr3.a((et5) objT12, cz2VarN10, sr9Var, cz2VarN11, null, cr3Var, null, cz2VarN12, uu5Var2, 100666422);
                uu5Var2.r(false);
            } else {
                e4aVar6 = e4aVar3;
                obj3 = obj;
                uu5Var2.i0(-298239685);
                uu5Var2.r(false);
            }
            if (((Boolean) e4aVar6.getValue()).booleanValue()) {
                uu5Var2.i0(-298154094);
                gu3 gu3Var16 = gu3.a;
                o37 o37VarE5 = q37.a.e();
                of5 of5Var4 = vah.b;
                oa8 oa8VarB3 = rn3.b0(o37VarE5, bf3.o());
                hour = oa8VarB3.q.getHour();
                minute = oa8VarB3.q.getMinute();
                z5 = gu3.c;
                z2a z2aVar4 = oah.a;
                Object[] objArr8 = new Object[0];
                b3 = 19;
                pq6 pq6Var4 = new pq6(new r8g(b3), new j4h((byte) 17), (byte) 29);
                zE = uu5Var2.e(hour) | uu5Var2.e(minute) | uu5Var2.h(z5);
                objT9 = uu5Var2.T();
                if (zE) {
                    objT9 = new et5() { // from class: iah
                        @Override // defpackage.et5
                        public final Object b() {
                            return new rah(hour, minute, 0, z5);
                        }
                    };
                    uu5Var2.t0(objT9);
                } else {
                    objT9 = new et5() { // from class: iah
                        @Override // defpackage.et5
                        public final Object b() {
                            return new rah(hour, minute, 0, z5);
                        }
                    };
                    uu5Var2.t0(objT9);
                }
                rah rahVar4 = (rah) bf3.Y(objArr8, pq6Var4, (et5) objT9, uu5Var2, 0);
                objT10 = uu5Var2.T();
                if (objT10 == obj3) {
                    objT10 = new t7g(e4aVar6, b3);
                    uu5Var2.t0(objT10);
                }
                cs4.t((et5) objT10, ul8.N(120917247, new czb((Object) rahVar4, (Object) e4aVar4, (Object) e4aVar5, (Object) e4aVar, (Object) e4aVar6, (byte) 21), uu5Var2), null, ul8.N(-752748355, new iu(e4aVar6, (byte) 7), uu5Var2), lyb.S, ul8.N(84236890, new f7e(rahVar4, (byte) 14), uu5Var2), null, null, uu5Var2, 1772598, 404);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-296300325);
                uu5Var2.r(false);
            }
            str4 = str9;
            z4 = z9;
            nk8Var3 = nk8Var8;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            str4 = str3;
            z4 = z2;
            nk8Var3 = nk8Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: g1j
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    c2i.i(str, et5Var, vt5Var, str4, z4, nk8Var3, (uu5) obj4, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(lke lkeVar, fz1 fz1Var, tke tkeVar, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar.b;
        tkeVar.getClass();
        uu5Var2.k0(2050320306);
        int i2 = i | (uu5Var2.g(lkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(tkeVar) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            kn5 kn5Var = cki.a;
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), g9h.n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var2, i2 & 126, 8);
            g9h.e(vubVarP, null, false, ul8.N(1337314433, new rj1((Object) lkeVar, (Object) fz1Var, (Object) d17VarW, (Object) tkeVar, (Object) kn5Var, (byte) 13), uu5Var2), uu5Var, 3072, 6);
            uu5Var2 = uu5Var;
            fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var2, i2 & 14, 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) lkeVar, (Object) fz1Var, (Object) tkeVar, i, (byte) 20);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    public static final nv9 k(l1i l1iVar) {
        ?? arrayList;
        ea8 ea8VarF;
        List list;
        yyh yyhVar = l1iVar.c;
        String strValueOf = String.valueOf(yyhVar.a);
        String str = l1iVar.a;
        Integer num = l1iVar.b;
        String str2 = l1iVar.e;
        bzh bzhVar = l1iVar.u;
        String strB = bzhVar != null ? bzhVar.b() : null;
        mp4 mp4Var = mp4.q;
        if (bzhVar == null || (list = bzhVar.a) == null) {
            arrayList = mp4Var;
        } else {
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add("https://" + ((String) it.next()));
            }
        }
        Double d = l1iVar.k;
        Integer num2 = l1iVar.l;
        Integer num3 = l1iVar.f;
        String str3 = l1iVar.w;
        if (str3 != null) {
            gu3 gu3Var = gu3.a;
            ea8VarF = gu3.F(str3);
        } else {
            ea8VarF = null;
        }
        String str4 = l1iVar.j;
        List list2 = l1iVar.r;
        if (list2 == null) {
            list2 = mp4Var;
        }
        List listP = bn1.P(l1iVar.h);
        String str5 = l1iVar.z;
        String str6 = l1iVar.o;
        List list3 = l1iVar.p;
        String str7 = l1iVar.d;
        String str8 = l1iVar.i;
        vth vthVar = l1iVar.v;
        List list4 = vthVar != null ? vthVar.a : null;
        String str9 = l1iVar.A;
        zi8 zi8Var = new zi8();
        zi8Var.put(zs6.t, String.valueOf(yyhVar.a));
        String str10 = yyhVar.c;
        if (str10 != null) {
        }
        Integer num4 = yyhVar.d;
        if (num4 != null) {
        }
        Integer num5 = yyhVar.e;
        if (num5 != null) {
        }
        String str11 = yyhVar.b;
        if (str11 != null) {
            zi8Var.put(zs6.z, str11);
        }
        return new nv9(strValueOf, str, num, str2, strB, arrayList, d, num2, num3, ea8VarF, str4, list2, listP, str5, str6, list3, str7, str8, list4, str9, null, zi8Var.b(), null, null, null, null, null, l1iVar.m, 131072000);
    }

    public static final b9e l(di0 di0Var, boolean z) {
        di0Var.getClass();
        gi0 gi0Var = di0Var.b;
        if (z) {
            return d9e.T(new w4i((byte) 14), gi0Var.c);
        }
        return d9e.T(new w4i((byte) 13), gi0Var.b);
    }

    public static boolean m(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    public static boolean n(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    public static boolean o(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean p(long[] jArr, long[] jArr2) {
        return Arrays.equals(jArr, jArr2);
    }

    public static final long q(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (fSqrt > 0.0f) {
            return kg5.a(f / fSqrt, f2 / fSqrt);
        }
        ds.i("Required distance greater than zero");
        return 0L;
    }

    public static fd5 r(di0 di0Var, gt5 gt5Var) {
        di0Var.getClass();
        return new fd5(l(di0Var, false), true, gt5Var);
    }

    public static final float s(float f) {
        return f - (((float) Math.floor((180.0f + f) / 360.0f)) * 360.0f);
    }

    public static final float t(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x0159  */
    /* JADX WARN: Code duplicated, block: B:108:0x0160  */
    /* JADX WARN: Code duplicated, block: B:110:0x0166  */
    /* JADX WARN: Code duplicated, block: B:113:0x016b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0172  */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:121:0x017d  */
    /* JADX WARN: Code duplicated, block: B:133:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107  */
    /* JADX WARN: Code duplicated, block: B:79:0x010e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0114  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x012c  */
    /* JADX WARN: Code duplicated, block: B:91:0x013a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    /* JADX WARN: Code duplicated, block: B:97:0x0149  */
    public static final nv9 u(nv9 nv9Var, vjh vjhVar, String str) {
        ea8 ea8VarF;
        String strA;
        String str2;
        List list;
        List list2;
        List list3;
        ArrayList arrayList;
        Iterator it;
        String str3;
        String str4;
        String str5;
        Integer num;
        Integer num2;
        List list4;
        Object next;
        String str6;
        List<xlh> list5;
        k3b k3bVar;
        Integer num3;
        k3b k3bVar2;
        String str7;
        nv9Var.getClass();
        str.getClass();
        if (vjhVar == null) {
            return nv9Var;
        }
        amh amhVar = vjhVar.o;
        if (amhVar != null && (list4 = amhVar.a) != null) {
            Iterator it2 = list4.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!edg.x0(((tfh) next).a, str, true));
            tfh tfhVar = (tfh) next;
            if (tfhVar == null || (list5 = tfhVar.b) == null) {
                str6 = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (xlh xlhVar : list5) {
                    Integer num4 = xlhVar.c;
                    if (num4 == null) {
                        num3 = null;
                    } else if (num4.intValue() == 3) {
                        num3 = 0;
                    } else if (num4.intValue() == 2) {
                        num3 = 1;
                    } else if (num4.intValue() == 1) {
                        num3 = 2;
                    } else {
                        num3 = null;
                    }
                    if (num3 == null || (str7 = xlhVar.b) == null) {
                        k3bVar2 = null;
                    } else {
                        if (xcg.X0(str7)) {
                            str7 = null;
                        }
                        if (str7 != null) {
                            k3bVar2 = new k3b(xcg.x1(10, str7), num3);
                        } else {
                            k3bVar2 = null;
                        }
                    }
                    if (k3bVar2 != null) {
                        arrayList2.add(k3bVar2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 == null || (k3bVar = (k3b) ql2.c1(arrayList2, v76.y(new ysc((byte) 14), new ysc((byte) 15)))) == null) {
                    str6 = null;
                } else {
                    str6 = (String) k3bVar.q;
                }
            }
            if (str6 != null) {
                gu3 gu3Var = gu3.a;
                ea8VarF = gu3.F(str6);
            }
            if (ea8VarF == null) {
                ea8VarF = nv9Var.j;
            }
            ea8 ea8Var = ea8VarF;
            strA = nv9Var.n;
            if (strA == null) {
                strA = vjhVar.a(str);
                if (strA == null) {
                    strA = vjhVar.a("US");
                }
            } else {
                if (xcg.X0(strA)) {
                    strA = null;
                }
                if (strA == null) {
                    strA = vjhVar.a(str);
                    if (strA == null) {
                        strA = vjhVar.a("US");
                    }
                }
            }
            String str8 = strA;
            str2 = nv9Var.o;
            if (str2 == null) {
                str2 = vjhVar.u;
            } else {
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = vjhVar.u;
                }
            }
            String str9 = str2;
            list = nv9Var.p;
            if (list == null) {
                list2 = vjhVar.x;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    it = list2.iterator();
                    while (it.hasNext()) {
                        str3 = ((pnh) it.next()).a;
                        if (xcg.X0(str3)) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            arrayList.add(str3);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        list3 = null;
                    } else {
                        list3 = arrayList;
                    }
                } else {
                    list3 = null;
                }
            } else {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    list3 = list;
                } else {
                    list2 = vjhVar.x;
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        it = list2.iterator();
                        while (it.hasNext()) {
                            str3 = ((pnh) it.next()).a;
                            if (xcg.X0(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                arrayList.add(str3);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            list3 = arrayList;
                        } else {
                            list3 = null;
                        }
                    } else {
                        list3 = null;
                    }
                }
            }
            str4 = nv9Var.k;
            if (str4 == null) {
                str4 = vjhVar.n;
            } else {
                if (xcg.X0(str4)) {
                    str4 = null;
                }
                if (str4 == null) {
                    str4 = vjhVar.n;
                }
            }
            String str10 = str4;
            str5 = nv9Var.q;
            if (str5 == null) {
                str5 = vjhVar.m;
            } else {
                if (xcg.X0(str5)) {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = vjhVar.m;
                }
            }
            String str11 = str5;
            num = nv9Var.i;
            if (num == null) {
                num2 = vjhVar.f;
            } else {
                num2 = num.intValue() > 0 ? num : null;
                if (num2 == null) {
                    num2 = vjhVar.f;
                }
            }
            return nv9.a(nv9Var, null, null, null, null, null, null, null, num2, ea8Var, str10, str8, str9, list3, str11, null, null, null, null, null, 268310783);
        }
        ea8VarF = null;
        if (ea8VarF == null) {
            ea8VarF = nv9Var.j;
        }
        ea8 ea8Var2 = ea8VarF;
        strA = nv9Var.n;
        if (strA == null) {
            strA = vjhVar.a(str);
            if (strA == null) {
                strA = vjhVar.a("US");
            }
        } else {
            if (xcg.X0(strA)) {
                strA = null;
            }
            if (strA == null) {
                strA = vjhVar.a(str);
                if (strA == null) {
                    strA = vjhVar.a("US");
                }
            }
        }
        String str12 = strA;
        str2 = nv9Var.o;
        if (str2 == null) {
            str2 = vjhVar.u;
        } else {
            if (xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = vjhVar.u;
            }
        }
        String str13 = str2;
        list = nv9Var.p;
        if (list == null) {
            list2 = vjhVar.x;
            if (list2 != null) {
                arrayList = new ArrayList();
                it = list2.iterator();
                while (it.hasNext()) {
                    str3 = ((pnh) it.next()).a;
                    if (xcg.X0(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                }
                if (arrayList.isEmpty()) {
                    list3 = arrayList;
                } else {
                    list3 = null;
                }
            } else {
                list3 = null;
            }
        } else {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                list3 = list;
            } else {
                list2 = vjhVar.x;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    it = list2.iterator();
                    while (it.hasNext()) {
                        str3 = ((pnh) it.next()).a;
                        if (xcg.X0(str3)) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            arrayList.add(str3);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        list3 = arrayList;
                    } else {
                        list3 = null;
                    }
                } else {
                    list3 = null;
                }
            }
        }
        str4 = nv9Var.k;
        if (str4 == null) {
            str4 = vjhVar.n;
        } else {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str4 = vjhVar.n;
            }
        }
        String str14 = str4;
        str5 = nv9Var.q;
        if (str5 == null) {
            str5 = vjhVar.m;
        } else {
            if (xcg.X0(str5)) {
                str5 = null;
            }
            if (str5 == null) {
                str5 = vjhVar.m;
            }
        }
        String str15 = str5;
        num = nv9Var.i;
        if (num == null) {
            num2 = vjhVar.f;
        } else {
            if (num.intValue() > 0) {
            }
            if (num2 == null) {
                num2 = vjhVar.f;
            }
        }
        return nv9.a(nv9Var, null, null, null, null, null, null, null, num2, ea8Var2, str14, str12, str13, list3, str15, null, null, null, null, null, 268310783);
    }

    public static ygc y(String str) {
        hb7 hb7Var = hc7.a;
        hb7Var.getClass();
        return (ygc) hb7Var.b(ygc.Companion.serializer(), str);
    }

    public static final String z(char c2) {
        String strValueOf = String.valueOf(c2);
        strValueOf.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c2));
        }
        if (c2 == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String lowerCase = upperCase.substring(1).toLowerCase(locale);
        lowerCase.getClass();
        return cCharAt + lowerCase;
    }

    public void x(tfi tfiVar) {
        String str = String.format("Still uploading heap dump; so far: %d", Long.valueOf(tfiVar.c()));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public void v(ufi ufiVar) {
    }

    public void w(iv ivVar) {
    }
}
